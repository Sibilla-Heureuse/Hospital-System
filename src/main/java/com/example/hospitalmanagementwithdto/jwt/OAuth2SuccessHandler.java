package com.example.hospitalmanagementwithdto.jwt;

import com.example.hospitalmanagementwithdto.model.User;
import com.example.hospitalmanagementwithdto.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public OAuth2SuccessHandler(JwtUtil jwtUtil,
                                UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException {

        // ── 1. Get OAuth2 user
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");

        //2. Load user from DB
        User user = userRepository.findByUsername(email)
                .orElseThrow();

        //3. Build UserDetails
        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole().name()))
        );

        //4. Generate JWT token
        String token = jwtUtil.generateToken(userDetails);

        //5. Redirect with token
        System.out.println("✔ OAuth2 login successful for: " + email);
        System.out.println("✔ JWT Token: " + token);

        // and I have to remember this (just new addition)Redirect to frontend with token
        getRedirectStrategy().sendRedirect(request, response,
                "/swagger-ui.html?token=" + token);
    }
}
