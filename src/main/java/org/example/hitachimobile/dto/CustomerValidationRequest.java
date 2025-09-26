package org.example.hitachimobile.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Email;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record CustomerValidationRequest(
        @NotNull(message = "DOB is required")
        @Past
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate birthDate,
        @NotNull(message = "Email is required")
        @Email(message = "Invalid email")
        String email) {
}
