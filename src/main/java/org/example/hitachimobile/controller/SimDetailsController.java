package org.example.hitachimobile.controller;

import lombok.AllArgsConstructor;
import org.example.hitachimobile.dto.SimOfferMapper;
import org.example.hitachimobile.dto.SimValidationRequest;
import org.example.hitachimobile.dto.SimValidationResponse;
import org.example.hitachimobile.exception.InvalidDetailsException;
import org.example.hitachimobile.model.SimDetails;
import org.example.hitachimobile.model.SimStatus;
import org.example.hitachimobile.service.SimDetailsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sim-details")
@AllArgsConstructor
public class SimDetailsController {
    private SimDetailsService simDetailsService;

    @PostMapping(path = "/validation")
    public ResponseEntity<SimValidationResponse> validateServiceNumberAndSimNumber(@RequestBody SimValidationRequest simValidationRequest) {
        try {
            SimDetails simDetails = simDetailsService
                    .checkServiceNumberAndSimNumberStatus(simValidationRequest.serviceNumber(), simValidationRequest.simNumber());

            if (simDetails.getSimStatus() == SimStatus.ACTIVE) {
                return ResponseEntity.status(HttpStatus.OK)
                        .body(new SimValidationResponse(List.of(),
                        "Subscriber Identity Module (SIM)already active"));
            }

            return ResponseEntity.status(HttpStatus.OK)
                    .body(
                            new SimValidationResponse(
                                    simDetails.getSimOffers()
                                            .stream()
                                            .map(SimOfferMapper::mapToDto)
                                            .collect(Collectors.toList()),
                                    ""
                            ));
        } catch (InvalidDetailsException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new SimValidationResponse(List.of(), e.getMessage()));
        }
    }
}
