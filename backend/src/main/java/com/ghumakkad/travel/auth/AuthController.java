package com.ghumakkad.travel.auth;

import com.ghumakkad.travel.auth.AuthDtos.AuthResponse;
import com.ghumakkad.travel.auth.AuthDtos.LoginRequest;
import com.ghumakkad.travel.auth.AuthDtos.RegisterRequest;
import com.ghumakkad.travel.auth.AuthDtos.UserResponse;
import jakarta.validation.Valid;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserRoleRepository userRoles;

    public AuthController(UserRepository users, PasswordEncoder passwordEncoder, JwtService jwtService, UserRoleRepository userRoles) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userRoles = userRoles;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        String email = normalise(request.email());
        if (users.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists");
        }
        User user = users.save(new User(request.name().trim(), email, passwordEncoder.encode(request.password())));
        //return new AuthResponse(jwtService.createToken(user), UserResponse.from(user));
        return toAuthResponse(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        // Same message whether the email or the password is wrong, so nobody can probe which emails exist.
        User user = users.findByEmail(normalise(request.email()))
                .filter(u -> passwordEncoder.matches(request.password(), u.getPasswordHash()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong email or password"));
        //return new AuthResponse(jwtService.createToken(user), UserResponse.from(user));
        return toAuthResponse(user);
    }

    /** Needs a valid token. Handy for checking that login works. */
    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {
        return users.findByEmail(authentication.getName())
                .map(user -> UserResponse.from(user, roleNameOf(user)))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }

    private static String normalise(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private AuthResponse toAuthResponse(User user) {
        UserResponse resp = UserResponse.from(user, roleNameOf(user));
        return new AuthResponse(jwtService.createToken(user), resp);
    }

    private String roleNameOf(User user) {
        return userRoles.findById(user.getRoleId())
            .map(UserRole::getRoleName)
            .orElseThrow(() -> new IllegalStateException("No role associated with this user"));
    }
}
