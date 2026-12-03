package com.ghumakkad.travel.auth;

import java.security.Principal;

/**
 * The logged-in user, read from the JWT on each request.
 * Controllers get it with @AuthenticationPrincipal AuthUser user.
 */
public record AuthUser(Long id, String email) implements Principal {

    @Override
    public String getName() {
        return email;
    }
}
