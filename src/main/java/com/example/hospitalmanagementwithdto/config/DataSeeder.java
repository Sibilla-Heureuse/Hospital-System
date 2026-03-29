package com.example.hospitalmanagementwithdto.config;

import com.example.hospitalmanagementwithdto.model.Role;
import com.example.hospitalmanagementwithdto.model.User;
import com.example.hospitalmanagementwithdto.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedUsers(UserRepository userRepository,
                                       PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ROLE_ADMIN);

                User doctor = new User();
                doctor.setUsername("doctor1");
                doctor.setPassword(passwordEncoder.encode("doctor123"));
                doctor.setRole(Role.ROLE_DOCTOR);

                User patient = new User();
                patient.setUsername("patient1");
                patient.setPassword(passwordEncoder.encode("patient123"));
                patient.setRole(Role.ROLE_PATIENT);

                userRepository.save(admin);
                userRepository.save(doctor);
                userRepository.save(patient);

                System.out.println("✔ Default users seeded.");
            }
        };
    }
}