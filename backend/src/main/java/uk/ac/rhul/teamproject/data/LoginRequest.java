package uk.ac.rhul.teamproject.data;

import jakarta.validation.constraints.NotBlank;

/**
 * Login request that asks for username and password.
 */
public record LoginRequest(@NotBlank(message = "Username is required") String username,

    @NotBlank(message = "Password is required") String password) {
}
