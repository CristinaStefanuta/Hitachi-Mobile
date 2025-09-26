package org.example.hitachimobile.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@Entity
public class CustomerAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;

    private String city;

    private String state;

    private Long zip;

    @ToString.Exclude
    @OneToMany(mappedBy = "address")
    private List<Customer> customers;
}
