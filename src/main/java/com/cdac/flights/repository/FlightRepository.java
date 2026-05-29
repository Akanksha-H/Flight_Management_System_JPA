package com.cdac.flights.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cdac.flights.model.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    
    
    Optional<Flight> findById(Long id); 
    Optional<Flight> findByFlightName(String flightName); 
    
    List<Flight> findBySource(String source);
    List<Flight> findByDestination(String destination);
    
    
    @Query("select f from Flight f where f.price = :price order by f.price desc")
    List<Flight> findByPriceSortedDesc(@Param("price") Double price);
    
    @Query("select f from Flight f where f.price = :price order by f.price")
    List<Flight> findByPriceSortedAsc(@Param("price") Double price);
}
