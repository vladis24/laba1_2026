package com.example.demo.repository;

import com.example.demo.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, String> {
    // Назва методу має точно відповідати імені поля у файлі Flight.java (FlightNumber)
    Flight findByFlightNumber(String flightNumber);
}