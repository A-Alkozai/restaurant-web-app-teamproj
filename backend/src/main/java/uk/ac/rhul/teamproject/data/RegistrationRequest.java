package uk.ac.rhul.teamproject.data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Registration request that asks for username and password.
 */
public record RegistrationRequest(
    @NotBlank(message = "Username is required") @Size(min = 3, max = 20,
        message = "Username must be between 3 and 20 characters") String username,

    @NotBlank(message = "Password is required") @Size(min = 8, max = 30,
        message = "Password must be between 8 and 30 characters") String password) {
}
