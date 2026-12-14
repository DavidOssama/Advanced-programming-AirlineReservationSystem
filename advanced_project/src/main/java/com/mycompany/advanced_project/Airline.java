 
/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
import java.util.ArrayList;
import java.util.List;

public class Airline implements Display {
    private int airlineID;
    private String name;
    private List<Flights> flights;

    public Airline(int airlineID, String name) {
        try {
            if (airlineID <= 0) {
                throw new IllegalArgumentException("airlineID cannot be zero or negative!");
            }

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty!");
            }

            for (int i = 0; i < name.length(); i++) {
                char n = name.charAt(i);
                if (!Character.isLetter(n) && n != ' ') {
                    throw new IllegalArgumentException("Name can only contain letters!");
                }
            }

            this.airlineID = airlineID;
            this.name = name.trim();
            this.flights = new ArrayList<>();
        } catch (IllegalArgumentException e) {
            System.out.println("Airline constructor error: " + e.getMessage());
            throw e;
        }
    }

    public int getAirlineID() {
        try {
            return airlineID;
        } catch (Exception e) {
            System.out.println("Airline getAirlineID error: " + e.getMessage());
            return 0;
        }
    }

    public String getName() {
        try {
            return name;
        } catch (Exception e) {
            System.out.println("Airline getName error: " + e.getMessage());
            return "";
        }
    }

    public List<Flights> getFlights() {
        try {
            return flights;
        } catch (Exception e) {
            System.out.println("Airline getFlights error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void addFlight(Flights flight) {
        try {
            if (flight == null) {
                throw new IllegalArgumentException("Flight cannot be null!");
            }
            if (flights.contains(flight)) {
                throw new IllegalStateException("Flight is already added to " + name + "!");
            }
            flights.add(flight);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Airline addFlight error: " + e.getMessage());
            throw e;
        }
    }

    public void removeFlight(Flights flight) {
        try {
            if (flight == null) {
                throw new IllegalArgumentException("Flight cannot be null!");
            }
            if (!flights.remove(flight)) {
                throw new IllegalStateException("Flight not found in " + name + "!");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Airline removeFlight error: " + e.getMessage());
            throw e;
        }
    }

    public void displayFlights() {
        try {
            if (flights == null) {
                throw new IllegalStateException("Flights list is not initialized!");
            }
            System.out.println("Flights for Airline: " + name + " (ID: " + airlineID + ")");
            if (flights.isEmpty()) {
                System.out.println("  No flights available.");
                return;
            }
            for (Flights f : flights) {
                f.displayInfo();
            }
        } catch (Exception e) {
            System.out.println("Airline displayFlights error: " + e.getMessage());
        }
    }

    @Override
    public void displayInfo() {
        try {
            System.out.println("=== Airline Info ===");
            System.out.println("ID: " + airlineID);
            System.out.println("Name: " + name);
            displayFlights();
        } catch (Exception e) {
            System.out.println("Airline displayInfo error: " + e.getMessage());
        }
    }
}