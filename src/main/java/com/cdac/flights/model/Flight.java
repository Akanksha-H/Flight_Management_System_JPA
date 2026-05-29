package com.cdac.flights.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "flights")
public class Flight {

    @Id 
    private Long id;
    private String flightName;
    private String source;
    private String destination;
    private double price;

    public Flight() {
        super();
    }

    public Flight(Long id, String flightName, String source, String destination, double price) {
        super();
        this.id = id;
        this.flightName = flightName;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFlightName() { return flightName; }
    public void setFlightName(String flightName) { this.flightName = flightName; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Flight [id=" + id + ", flightName=" + flightName + ", source=" + source + ", destination=" + destination + ", price=" + price + "]";
    }
}
