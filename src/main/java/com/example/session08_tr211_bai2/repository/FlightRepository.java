package com.example.session08_tr211_bai2.repository;

import com.example.session08_tr211_bai2.model.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    boolean existsByIdAndDepartureTimeAfter(Long id, LocalDateTime departureTime);
}