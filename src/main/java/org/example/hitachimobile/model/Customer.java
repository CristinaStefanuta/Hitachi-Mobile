package org.example.hitachimobile.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String cnp;

    private LocalDate birthDate;

    private String firstName;

    private String lastName;

    private String email;

    @ManyToOne
    @JoinColumn(name = "addressId")
    private CustomerAddress address;

    @OneToOne
    @JoinColumn(name = "simId")
    private SimDetails simDetails;

}
