package org.example.hitachimobile.dto;

import org.example.hitachimobile.model.SimOffer;

public class SimOfferMapper {
    public static SimOfferDto mapToDto(SimOffer offer) {
        return new SimOfferDto(offer.getOfferName(), offer.getCallQuantity(), offer.getCost(), offer.getDataQuantity(), offer.getDuration());
    }
}
