package com.cdac.flights.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.cdac.flights.model.Flight;
import com.cdac.flights.service.FlightService;


@Controller
public class FlightController {
	
	@Autowired
	private FlightService flightService;
	
	@GetMapping("/")
	public String getHome() {
		return "home";
	}
	
	@GetMapping("/viewFlights")
	public String viewFlights(Model model) {
		
		model.addAttribute(
				"flights",
				flightService.getAllFlights()
				);
		return "viewFlights";
		
	}
	
	@GetMapping("/addFlight")
	public String addFlightPage(Model model) {
		
		model.addAttribute(
				"flight",
				new Flight()
				);
		return "addFlight";
	}
	
	@PostMapping("/saveFlight")
	public String saveFlight(@ModelAttribute Flight flight) {
		flightService.saveFlight(flight); 
		return "redirect:/viewFlights";
	}
	
	@GetMapping("deleteFlight/{id}")
	public String deleteFlight(@PathVariable Long id) {
		
		flightService.deleteFlight(id);
		return "redirect:/viewFlights";
	}
	

	@PostMapping("/updateFlight")
	public String updateFlight(@ModelAttribute Flight flight) {
		flightService.saveFlight(flight); 
		return "redirect:/viewFlights";
	}
	
	@GetMapping("/editFlight/{id}")
	public String getFlightById(@PathVariable Long id, Model model) {
		
		model.addAttribute("flight",flightService.getFlightById(id));
		return "editFlight";
	}	
	
    // 1. Search by exact Name
    @GetMapping("/searchByName")
    public String searchByName(@RequestParam("name") String name, Model model) {
        Flight flight = flightService.getFlightByName(name);
        // If found, wrap it in a List so the <c:forEach> on the JSP page doesn't break
        List<Flight> results = (flight != null) ? List.of(flight) : List.of();
        model.addAttribute("flights", results);
        return "viewFlights";
    }

    // 2. Filter by Source Station
    @GetMapping("/searchBySource")
    public String searchBySource(@RequestParam("source") String source, Model model) {
        model.addAttribute("flights", flightService.getFlightBySource(source));
        return "viewFlights";
    }

    // 3. Filter by Destination Station
    @GetMapping("/searchByDestination")
    public String searchByDestination(@RequestParam("destination") String destination, Model model) {
        model.addAttribute("flights", flightService.getFlightByDestination(destination));
        return "viewFlights";
    }

    // 4. Filter by Price & Sort Order combined
    @GetMapping("/sortByPrice")
    public String sortByPrice(@RequestParam("price") Double price, 
                              @RequestParam("sort") String sort, 
                              Model model) {
        List<Flight> sortedFlights;
        if ("desc".equalsIgnoreCase(sort)) {
            sortedFlights = flightService.getFlightByPriceSortedDesc(price);
        } else {
            sortedFlights = flightService.getFlightByPriceSortedAsc(price);
        }
        model.addAttribute("flights", sortedFlights);
        return "viewFlights";
    }


}