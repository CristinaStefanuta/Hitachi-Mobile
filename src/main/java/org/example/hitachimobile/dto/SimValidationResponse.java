package org.example.hitachimobile.dto;

import java.util.List;

public record SimValidationResponse(List<SimOfferDto> simOffers, String message) {
}
