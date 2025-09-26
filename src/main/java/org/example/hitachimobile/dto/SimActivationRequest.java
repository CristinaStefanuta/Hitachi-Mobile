package org.example.hitachimobile.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record SimActivationRequest(
        @NotNull
        @Pattern(regexp = "^[0-9]{15}$")
        String cnp,
        @NotNull
        String firstName,
        @NotNull
        String lastName,
        @NotNull
        LocalDate dateOfBirth
) {
}
