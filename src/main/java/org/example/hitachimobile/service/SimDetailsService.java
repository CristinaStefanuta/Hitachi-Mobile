package org.example.hitachimobile.service;

import lombok.AllArgsConstructor;
import org.example.hitachimobile.exception.InvalidDetailsException;
import org.example.hitachimobile.model.SimDetails;
import org.example.hitachimobile.repository.SimDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class SimDetailsService {
    private SimDetailsRepository simDetailsRepository;

    private static final Integer SERVICE_NUMBER_DIGITS = 10;
    private static final Integer SIM_NUMBER_DIGITS = 10;

    public SimDetails checkServiceNumberAndSimNumberStatus(Long serviceNumber, Long simNumber) throws InvalidDetailsException {
        if (isInvalidServiceNumber(serviceNumber) || isInvalidSimNumber(simNumber)) {
            throw new InvalidDetailsException();
        }

        Optional<SimDetails> simDetails = simDetailsRepository.findFirstByServiceNumberAndSimNumber(serviceNumber, simNumber);

        return simDetails.orElseThrow(InvalidDetailsException::new);
    }

    private Boolean isInvalidServiceNumber(Long serviceNumber) {
        return serviceNumber < Math.pow(10, SERVICE_NUMBER_DIGITS - 1) ||  serviceNumber >= Math.pow(10, SERVICE_NUMBER_DIGITS);
    }

    private Boolean isInvalidSimNumber(Long simNumber) {
        return simNumber < Math.pow(10, SIM_NUMBER_DIGITS - 1) || simNumber >= Math.pow(10, SIM_NUMBER_DIGITS);
    }
}
