package org.example.hitachimobile.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class SimOffer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer callQuantity;

    private Integer cost;

    private Integer dataQuantity;

    private Integer duration;

    private String offerName;

    @ManyToOne
    @JoinColumn(name = "simId")
    private SimDetails simDetails;
}
