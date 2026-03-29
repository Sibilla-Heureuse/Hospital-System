package com.example.hospitalmanagementwithdto.service;

import com.example.hospitalmanagementwithdto.model.Role;
import com.example.hospitalmanagementwithdto.model.User;
import com.example.hospitalmanagementwithdto.repository.UserRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class OAuth2UserServiceImpl extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    public OAuth2UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest)
            throws OAuth2AuthenticationException {

        // Here we 1. Load user from Google
        OAuth2User oAuth2User = super.loadUser(userRequest);

        // Then 2. Get email from Google profile ──────────
        String email = oAuth2User.getAttribute("email");
        String name  = oAuth2User.getAttribute("name");

        // and  3. Check if user exists in our DB ─────────
        userRepository.findByUsername(email).orElseGet(() -> {
            // 4. If not, then we create new user 
            User newUser = new User();
            newUser.setUsername(email);
            newUser.setPassword("OAUTH2_USER"); // no password for OAuth2 users
            newUser.setRole(Role.ROLE_PATIENT); // default role
            System.out.println("✔ New OAuth2 user created: " + email);
            return userRepository.save(newUser);
        });

        return oAuth2User;
    }
}