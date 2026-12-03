package com.ghumakkad.travel.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Request and response bodies for the /api/auth endpoints. */
public final class AuthDtos {

    private AuthDtos() {
    }

    public record RegisterRequest(
            @NotBlank @Size(max = 100) String name,
            @NotBlank @Email String email,
            // BCrypt only uses the first 72 bytes, so cap it there.
            @NotBlank @Size(min = 8, max = 72) String password) {
    }

    public record LoginRequest(
            @NotBlank @Email String email,
            @NotBlank String password) {
    }

    public record UserResponse(Long id, String name, String email, String role) {
        static UserResponse from(User user, String roleName) {
            return new UserResponse(user.getId(), user.getName(), user.getEmail(), roleName);
        }
    }

    public record AuthResponse(String token, UserResponse user) {
    }
}
