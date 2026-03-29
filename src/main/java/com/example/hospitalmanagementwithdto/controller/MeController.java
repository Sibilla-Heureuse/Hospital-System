package com.example.hospitalmanagementwithdto.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "User", description = "Current user info")
public class MeController {

    @Operation(summary = "Get current authenticated user profile")
    @GetMapping("/me")
    public ResponseEntity<?> getMe() {
        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        return ResponseEntity.ok(Map.of(
                "username", auth.getName(),
                "role", auth.getAuthorities()
                        .iterator().next().getAuthority(),
                "isAuthenticated", auth.isAuthenticated()
        ));
    }
}
