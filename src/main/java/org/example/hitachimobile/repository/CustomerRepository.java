package org.example.hitachimobile.repository;

import org.example.hitachimobile.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    Optional<Customer> findByBirthDateAndEmail(LocalDate birthDate, String email);
    Optional<Customer> findByFirstNameAndLastNameAndEmail(String firstName, String lastName, String email);
    Optional<Customer> findByCnp(String cnp);
}
