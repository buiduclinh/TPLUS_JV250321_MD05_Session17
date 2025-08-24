package com.example.ra.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "buses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String licensePlate;

    private Integer capacity;

    @Enumerated(EnumType.STRING)
    private TypeSeat typeSeat;

    public enum TypeSeat {
        STANDARD, VIP, LUXURY
    }
    private Integer seatQuantity;
}