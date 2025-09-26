package org.example.hitachimobile.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public record UpdateAddressRequest(
        @NotNull(message = "Address is required!")
        @Length(max = 25, message = "Address should be maximum of 25 characters")
        String address,
        @NotNull(message = "Pin is required!")
        @Pattern(regexp = "^[0-9]{6}$", message = "Pin should be 6 digit number")
        String pin,
        @NotNull(message = "City is required!")
        @Pattern(regexp = "^[a-zA-Z ]*$", message = "City should not contain any special characters except space")
        String city,
        @NotNull(message = "State is required!")
        @Pattern(regexp = "^[a-zA-Z ]*$", message = "State should not contain any special characters except space")
        String state
) {
}
