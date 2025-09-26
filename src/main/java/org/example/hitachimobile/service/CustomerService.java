package org.example.hitachimobile.service;

import lombok.AllArgsConstructor;
import org.example.hitachimobile.exception.CustomerNotFoundException;
import org.example.hitachimobile.exception.DetailsDoesNotExistException;
import org.example.hitachimobile.exception.InvalidEmailException;
import org.example.hitachimobile.model.Customer;
import org.example.hitachimobile.model.CustomerAddress;
import org.example.hitachimobile.model.SimDetails;
import org.example.hitachimobile.model.SimStatus;
import org.example.hitachimobile.repository.CustomerRepository;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CustomerService {
    private CustomerRepository customerRepository;

    public void findByBirthDateAndEmail(LocalDate birthDate, String email) throws DetailsDoesNotExistException {
        customerRepository
                .findByBirthDateAndEmail(birthDate, email)
                .orElseThrow(DetailsDoesNotExistException::new);
    }

    public void confirmEmail(String firstName, String lastName, String email) throws InvalidEmailException {
        customerRepository
                .findByFirstNameAndLastNameAndEmail(firstName, lastName, email)
                .orElseThrow(InvalidEmailException::new);
    }

    public CustomerAddress updateAddress(UUID id, String address, String pin, String city, String state) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(id).orElseThrow(CustomerNotFoundException::new);

        CustomerAddress customerAddress = customer.getAddress();

        customerAddress.setAddress(address);
        customerAddress.setCity(city);
        customerAddress.setState(state);
        customerAddress.setZip(Long.parseLong(pin));

        customer.setAddress(customerAddress);

        customerRepository.save(customer);
        return customerAddress;
    }

    public void activateCustomerSim(String cnp) throws CustomerNotFoundException {
        Customer customer = customerRepository.findByCnp(cnp).orElseThrow(CustomerNotFoundException::new);

        SimDetails simDetails = customer.getSimDetails();
        simDetails.setSimStatus(SimStatus.ACTIVE);
        customer.setSimDetails(simDetails);

        customerRepository.save(customer);
    }
}
