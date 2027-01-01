package com.urlshortener.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StartRegistrationRequest(

        @NotBlank(message = "First name is required")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100)
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email address")
        @Size(max = 254)
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 12, max = 72)
        String password,

        @NotBlank(message = "Confirm password is required")
        String confirmPassword,

        @Pattern(
                regexp = "^$|^\\+?[1-9]\\d{7,14}$",
                message = "Invalid phone number"
        )
        String phoneNumber

) {

    public boolean passwordsMatch() {
        return password != null
                && password.equals(confirmPassword);
    }
}