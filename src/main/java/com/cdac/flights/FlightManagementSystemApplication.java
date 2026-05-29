package com.cdac.flights;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.cdac.flights.model.Flight;
import com.cdac.flights.service.FlightService;

@SpringBootApplication
public class FlightManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlightManagementSystemApplication.class, args);
    }

    @Bean
    CommandLineRunner loadFlightData(FlightService service) {
        return args -> {
            if (service.getAllFlights().isEmpty()) {
                List<Flight> initialFlights = List.of(
                    new Flight(101L, "Air India AI-101", "Mumbai", "Delhi", 5500.0),
                    new Flight(102L, "IndiGo 6E-2042", "Bengaluru", "Mumbai", 4200.0),
                    new Flight(103L, "SpiceJet SG-341", "Delhi", "Goa", 6800.0)
                );
                
                for (Flight flight : initialFlights) {
                    service.saveFlight(flight);
                }
                
                System.out.println(">>> Initial flight data successfully seeded into MySQL database! <<<");
                
                System.out.println("Get all Flights: " + service.getAllFlights() + "\n=======================================\n");
    			
    			System.out.println("Get Flight by ID 101: " + service.getFlightById(101L) + "\n=======================================\n");
    			
    			System.out.println("Get Flight by Name: " + service.getFlightByName("IndiGo 6E-2042") + "\n=======================================\n");
    			
    			System.out.println("Get Flights by Source (Mumbai): " + service.getFlightBySource("Mumbai") + "\n=======================================\n");
    			
    			System.out.println("Get Flights by Destination (Goa): " + service.getFlightByDestination("Goa") + "\n=======================================\n");
    			
    			System.out.println("Get Flights by Price sorted Descending (4200): " + service.getFlightByPriceSortedDesc(4200.0) + "\n=======================================\n");
    			
    			System.out.println("Get Flights by Price sorted Ascending (4200): " + service.getFlightByPriceSortedAsc(4200.0) + "\n=======================================\n");
            }
        };
    }
}
