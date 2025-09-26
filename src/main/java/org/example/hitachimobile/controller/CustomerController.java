package org.example.hitachimobile.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.hitachimobile.dto.CustomerValidationRequest;
import org.example.hitachimobile.dto.ConfirmEmailRequest;
import org.example.hitachimobile.dto.SimActivationRequest;
import org.example.hitachimobile.dto.UpdateAddressRequest;
import org.example.hitachimobile.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@AllArgsConstructor
@Validated
public class CustomerController {
    private CustomerService customerService;

    @PostMapping(path = "/validation")
    public ResponseEntity<String> validateCustomer(@RequestBody @Valid CustomerValidationRequest request) {
        customerService.findByBirthDateAndEmail(request.birthDate(), request.email());
        return ResponseEntity.ok().build();
    }

    @PostMapping(path = "/email-confirmation")
    public ResponseEntity<String> confirmEmail(@RequestBody @Valid ConfirmEmailRequest request) {
        customerService.confirmEmail(request.firstName(), request.lastName(), request.email());
        return ResponseEntity.ok().build();
    }

    @PostMapping(path = "/sim-activation")
    public ResponseEntity<String> activateSim(@RequestBody @Valid SimActivationRequest request) {
        customerService.activateCustomerSim(request.cnp());
        return ResponseEntity.status(HttpStatus.OK).body("Sim activated");
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<String> updateAddress(@RequestBody @Valid UpdateAddressRequest request, @PathVariable UUID id) {
        return ResponseEntity.ok().body(
                customerService.updateAddress(id, request.address(), request.pin(), request.city(), request.state())
                        .toString()
        );
    }
}
