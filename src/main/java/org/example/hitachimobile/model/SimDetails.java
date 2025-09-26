package org.example.hitachimobile.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Data
public class SimDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long serviceNumber;

    private Long simNumber;

    private SimStatus simStatus;

    @OneToMany(mappedBy = "simDetails")
    @ToString.Exclude
    private List<SimOffer> simOffers;

    @OneToOne(mappedBy = "simDetails")
    @ToString.Exclude
    private Customer customer;
}
