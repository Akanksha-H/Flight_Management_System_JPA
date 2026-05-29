package com.cdac.flights.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cdac.flights.model.Flight;
import com.cdac.flights.repository.FlightRepository;

@Service
public class FlightService {
    
    @Autowired
    private FlightRepository repo;
    
    public Flight getFlightById(Long id) {
        return repo.findById(id).orElse(null);
    }

   
    public Flight saveFlight(Flight flight) {
        return repo.save(flight);
    }
    
    public List<Flight> getAllFlights() {
        return repo.findAll();
    }
    
    public Flight getFlightByName(String flight) {
        return repo.findByFlightName(flight).orElse(null);
    }
    
    public List<Flight> getFlightBySource(String source){
        return repo.findBySource(source);
    }
    
    public List<Flight> getFlightByDestination(String destination){
        return repo.findByDestination(destination);
    }
    
    public List<Flight> getFlightByPriceSortedDesc(Double price){
        return repo.findByPriceSortedDesc(price);
    }
    
    public List<Flight> getFlightByPriceSortedAsc(Double price){
        return repo.findByPriceSortedAsc(price);
    }
    
    
    public void addFlight(Flight flight) {
        repo.save(flight);
    }

    
    public void deleteFlight(Long id) {
        repo.deleteById(id);
    }

    public void updateFlight(Flight updatedFlight) {
        repo.save(updatedFlight); 
    }
}
