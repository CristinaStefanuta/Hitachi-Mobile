package org.example.hitachimobile.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public record ConfirmEmailRequest(
        @NotNull(message = "Firstname is required")
        @Length(max = 15, message = "Firstname should be a maximum of 15 characters")
        @Pattern(regexp = "^[A-Za-z]*$", message = "Firstname should contain only letters")
        String firstName,
        @NotNull(message = "Lastname is required")
        @Length(max = 15, message = "Lastname should be a maximum of 15 characters")
        @Pattern(regexp = "^[A-Za-z]*$", message = "Lastname should contain only letters")
        String lastName,
        @NotNull(message = "Email is required")
        @Email(message = "Email should have a valid format")
        String email
) {
}
