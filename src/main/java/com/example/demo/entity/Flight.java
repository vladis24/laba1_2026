package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "flight")
@Data
public class Flight {
    @Id
    private String flight_id;

    @ManyToOne
    @JoinColumn(name = "departure_city_id")
    private City departureCity;

    @ManyToOne
    @JoinColumn(name = "arrival_city_id")
    private City arrivalCity;

    @Column(name = "departure_time")
    private OffsetDateTime departureTime; // Змінили назву

    @Column(name = "arrival_time")
    private OffsetDateTime arrivalTime;   // Змінили назву

    @Column(name = "flight_number")
    private String flightNumber;          // Змінили назву на таку, як у Репозиторії

    private String price;
}