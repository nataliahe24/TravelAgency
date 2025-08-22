package org.example;

import java.util.Date;

public class Flight extends Products{
    public Date departureTime;
    public Date arrivalTime;
    public String airline;
    public String flightNumber;

    public Flight(double price, String description, Date departureTime, Date arrivalTime, String airline, String flightNumber) {
        super(price, description);
    }

    public Date getDepartureTime() {
        return departureTime;
    }

    public Date getArrivalTime() {
        return arrivalTime;
    }

    public String getAirline() {
        return airline;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
}
