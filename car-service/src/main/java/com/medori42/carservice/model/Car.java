package com.medori42.carservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Car Entity.
 *
 * @author Medori42
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue
    private Long id;
    private String brand;
    private String licensePlate;
    private String model;
    private Long clientId;

    @Transient
    @ManyToOne
    private Client client;
}
