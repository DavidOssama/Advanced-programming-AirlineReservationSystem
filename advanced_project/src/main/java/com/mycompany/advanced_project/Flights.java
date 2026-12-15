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
    import java.util.Comparator;
    import java.util.List;

    public class Flights implements Display , Comparable<Flights>{
        private int flightID;
        private String country;
        private String destination;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private boolean isCancellable = false;
    private ArrayList<Seat> seats;

    public Flights(int flightID, String destination, double price, String country, String departureTime, String arrivalTime) {
        try {
            if (flightID <= 0) {
                throw new IllegalArgumentException("Flight ID must be greater than zero!");
            }
            if (destination == null || destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Destination cannot be empty!");
            }
            if (country == null || country.trim().isEmpty()) {
                throw new IllegalArgumentException("Country of arrival cannot be empty!");
            }
            if (price <= 0) {
                throw new IllegalArgumentException("Flight price must be greater than zero!");
            }
            if (departureTime == null || departureTime.trim().isEmpty()) {
                throw new IllegalArgumentException("Departure time cannot be empty!");
            }
            if (arrivalTime == null || arrivalTime.trim().isEmpty()) {
                throw new IllegalArgumentException("Arrival time cannot be empty!");
            }

            this.flightID = flightID;
            this.destination = destination.trim();
            this.price = price;
            this.country = country.trim();
            this.departureTime = departureTime.trim();
            this.arrivalTime = arrivalTime.trim();
            this.seats = new ArrayList<>();
        } catch (IllegalArgumentException e) {
            System.out.println("Flight constructor error: " + e.getMessage());
            throw e;
        }
    }

    
    @Override
    public int compareTo(Flights other) {
        try {
            if (other == null) {
                throw new IllegalArgumentException("Cannot compare Flight with null!");
            }
            return Double.compare(this.price, other.price);
        } catch (IllegalArgumentException e) {
            System.out.println("compareTo error: " + e.getMessage());
            return 0;
        }
    }
    
    
    public void addSeat(Seat seat) {
        try {
            if (seat == null) {
                throw new IllegalArgumentException("Seat cannot be null!");
            }
            seats.add(seat);
        } catch (IllegalArgumentException e) {
            System.out.println("Flight addSeat error: " + e.getMessage());
            throw e;
        }
    }

    public ArrayList<Seat> getAvailableSeats() {
        try {
            ArrayList<Seat> available = new ArrayList<>();
            if (seats == null) {
                throw new IllegalStateException("Seats list is not initialized!");
            }
            for (Seat s : seats) {
                if (s != null && s.getisAvailable()) {
                    available.add(s);
                }
            }
            return available;
        } catch (Exception e) {
            System.out.println("Flight getAvailableSeats error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public int getflightID() {
        try {
            return flightID;
        } catch (Exception e) {
            System.out.println("Flight getflightID error: " + e.getMessage());
            return 0;
        }
    }

    public void setFlightID(int flightID) {
        try {
            if (flightID <= 0) {
                throw new IllegalArgumentException("Flight ID must be greater than zero!");
            }
            this.flightID = flightID;
        } catch (IllegalArgumentException e) {
            System.out.println("Flight setFlightID error: " + e.getMessage());
            throw e;
        }
    }

        public String getCountry() {
        try {
            return country;
        } catch (Exception e) {
            System.out.println("Flight getCountry error: " + e.getMessage());
            return "";
        }
    }
    public String getDestination() {
        try {
            return destination;
        } catch (Exception e) {
            System.out.println("Flight getDestination error: " + e.getMessage());
            return "";
        }
    }

    public void setDestination(String destination) {
        try {
            if (destination == null || destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Destination cannot be empty!");
            }
            this.destination = destination.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Flight setDestination error: " + e.getMessage());
            throw e;
        }
    }
        public void setCountry(String country) {
        try {
            if (destination == null || destination.trim().isEmpty()) {
                throw new IllegalArgumentException("Country cannot be empty!");
            }
            this.country = country.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Flight setCountry error: " + e.getMessage());
            throw e;
        }
    }

    public double getPrice() {
        try {
            return price;
        } catch (Exception e) {
            System.out.println("Flight getPrice error: " + e.getMessage());
            return 0.0;
        }
    }

    public boolean isCancellable() {
        try {
            return isCancellable;
        } catch (Exception e) {
            System.out.println("Flight isCancellable error: " + e.getMessage());
            return false;
        }
    }

    public void setCancellable(boolean cancellable) {
        try {
            this.isCancellable = cancellable;
        } catch (Exception e) {
            System.out.println("Flight setCancellable error: " + e.getMessage());
        }
    }

    public void displayInfo() {
        try {
            System.out.println("Flight #" + flightID + " | To: " + destination + " (" + country + ")"
                    + " | Dep: " + departureTime + " | Arr: " + arrivalTime
                    + " | Base Price: " + price + " | Available Seats: " + getAvailableSeats().size());
        } catch (Exception e) {
            System.out.println("Flight displayFlight error: " + e.getMessage());
        }
    }
    
    
    
}
