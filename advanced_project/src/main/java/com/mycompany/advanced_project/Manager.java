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
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Manager implements Display {
    private int managerID;
    private String name;
    private String email;
    private Booking booking;
    private Airline airline;

    private List<Airline> airlines = new ArrayList<>();
    private List<Flights> flights = new ArrayList<>();
    private List<Passengers> passengers = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public Manager(int managerID, String name, String email) {
        try {
            if (managerID <= 0) {
                throw new IllegalArgumentException("Manager ID must be > 0!");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty!");
            }
            if (email == null || !email.contains("@gmail")) {
                throw new IllegalArgumentException("Invalid email!");
            }
            this.managerID = managerID;
            this.name = name.trim();
            this.email = email.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Manager constructor error: " + e.getMessage());
            throw e;
        }
    }

    // --- LOAD / REGISTER EXISTING DATA ---
    public void addAirline(Airline a) {
        try {
            if (a == null) {
                throw new IllegalArgumentException("Airline cannot be null!");
            }
            if (!airlines.contains(a)) {
                airlines.add(a);
            }
            this.airline = a;
        } catch (IllegalArgumentException e) {
            System.out.println("Manager addAirline error: " + e.getMessage());
            throw e;
        }
    }

    public void addFlight(Flights f) {
        try {
            if (f == null) {
                throw new IllegalArgumentException("Flight cannot be null!");
            }
            if (!flights.contains(f)) {
                flights.add(f);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Manager addFlight error: " + e.getMessage());
            throw e;
        }
    }

    public void addBooking(Booking b, Passengers p) {
        try {
            if (b == null) {
                throw new IllegalArgumentException("Booking cannot be null!");
            }
            if (!bookings.contains(b)) {
                bookings.add(b);
            }
            if (p != null) {
                if (!passengers.contains(p)) {
                    passengers.add(p);
                }
                if (!p.getBookings().contains(b)) {
                    p.getBookings().add(b);
                }
            }
            this.booking = b;
        } catch (IllegalArgumentException e) {
            System.out.println("Manager addBooking error: " + e.getMessage());
            throw e;
        }
    }

    // --- MODIFY EXISTING DATA ---
    public void modifyFlight(Flights f, String newDestination, double newPrice, boolean cancellable) {
        try {
            if (f == null) {
                throw new IllegalArgumentException("Flight cannot be null!");
            }
            if (!flights.contains(f)) {
                throw new IllegalStateException("Flight is not on manager's screen!");
            }
            if (newDestination != null && !newDestination.trim().isEmpty()) {
                f.setDestination(newDestination.trim());
            }
            if (newPrice <= 0) {
                throw new IllegalArgumentException("Price must be > 0!");
            }
            f.setCancellable(cancellable);
            System.out.println("Flight #" + f.getflightID() + " updated.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Manager modifyFlight error: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("Manager modifyFlight unexpected error: " + e.getMessage());
        }
    }

    public void modifyBooking(Booking b, String newDate, Seat newSeat) {
        try {
            if (b == null) {
                throw new IllegalArgumentException("Booking cannot be null!");
            }
            if (!bookings.contains(b)) {
                throw new IllegalStateException("Booking is not on manager's screen!");
            }
            if (newDate != null && !newDate.trim().isEmpty()) {
                b.setBookingDate(newDate.trim());
            }
            if (newSeat != null) {
                if (!newSeat.getisAvailable()) {
                    throw new IllegalStateException("New seat is already booked!");
                }
                if (b.getSeat() != null) {
                    b.getSeat().isAvailable = true;
                }
                b.setSeat(newSeat);
                newSeat.isAvailable = false;
                b.calculatePrice();
            }
            this.booking = b;
            System.out.println("Booking #" + b.getBookingID() + " updated.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Manager modifyBooking error: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("Manager modifyBooking unexpected error: " + e.getMessage());
        }
    }

    // --- DROP ---
    public void dropAirline(Airline a) {
        try {
            if (a == null) {
                throw new IllegalArgumentException("Airline cannot be null!");
            }
            airlines.remove(a);
            if (this.airline == a) {
                this.airline = null;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Manager dropAirline error: " + e.getMessage());
            throw e;
        }
    }

    public void dropFlight(Flights f) {
        try {
            if (f == null) {
                throw new IllegalArgumentException("Flight cannot be null!");
            }
            flights.remove(f);
        } catch (IllegalArgumentException e) {
            System.out.println("Manager dropFlight error: " + e.getMessage());
            throw e;
        }
    }

    public void dropPassenger(Passengers p) {
        try {
            if (p == null) {
                throw new IllegalArgumentException("Passenger cannot be null!");
            }
            passengers.remove(p);
        } catch (IllegalArgumentException e) {
            System.out.println("Manager dropPassenger error: " + e.getMessage());
            throw e;
        }
    }

    public List<Flights> getFlights() {
        return flights;
    }

    // --- SORT (Generic Arrays.sort using Comparable<Flights>) ---
    public void sortFlights() {
        try {
            if (flights == null || flights.isEmpty()) {
                throw new IllegalStateException("No flights available to sort!");
            }
            Flights[] flightArray = flights.toArray(new Flights[0]);
            Arrays.sort(flightArray);
            flights = new ArrayList<>(Arrays.asList(flightArray));
        } catch (IllegalStateException e) {
            System.out.println("Manager sortFlights error: " + e.getMessage());
            throw e;
        }
    }

    // --- CANCEL ---
    public void cancelBooking(Booking b) {
        try {
            if (b == null) {
                throw new IllegalArgumentException("Booking cannot be null!");
            }
            b.cancel();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Manager cancelBooking error: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public void displayInfo() {
        try {
            System.out.println("================ MANAGER LIVE SCREEN ================");
            System.out.println("Operator: " + name + " (ID: " + managerID + ")");

            System.out.println("\n--- Airlines (" + airlines.size() + ") ---");
            for (Airline a : airlines) {
                if (a != null) {
                    a.displayInfo();
                }
            }

            System.out.println("\n--- Flights (" + flights.size() + ") ---");
            for (Flights f : flights) {
                if (f != null) {
                    f.displayInfo();
                }
            }

            System.out.println("\n--- Passengers (" + passengers.size() + ") ---");
            for (Passengers p : passengers) {
                if (p != null) {
                    p.displayInfo();
                }
            }

            System.out.println("\n--- Bookings (" + bookings.size() + ") ---");
            for (Booking b : bookings) {
                if (b != null) {
                    b.displayInfo();
                }
            }
            System.out.println("====================================================");
        } catch (Exception e) {
            System.out.println("Manager displayInfo error: " + e.getMessage());
        }
    }
}