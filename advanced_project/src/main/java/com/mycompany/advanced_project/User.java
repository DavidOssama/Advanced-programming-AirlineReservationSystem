/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.advanced_project;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Andrew
 */

public class User implements Display {
    private int UserID;
    private String name;
    private String email;
    private List<Booking> bookings;

    public User(int UserID, String name, String email) {
        try {
            if (UserID <= 0) {
                throw new IllegalArgumentException("UserID cannot be zero or negative!");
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

            if (email == null || email.trim().isEmpty()) {
                throw new IllegalArgumentException("Email cannot be empty!");
            }

            if (!email.contains("@gmail")) {
                throw new IllegalArgumentException("Invalid email format!");
            }

            this.UserID = UserID;
            this.name = name.trim();
            this.email = email.trim();
            this.bookings = new ArrayList<>();
        } catch (IllegalArgumentException e) {
            System.out.println("User constructor error: " + e.getMessage());
            throw e;
        }
    }

    public int getUserID() {
        try {
            return UserID;
        } catch (Exception e) {
            System.out.println("User getUserID error: " + e.getMessage());
            return 0;
        }
    }

    public String getName() {
        try {
            return name;
        } catch (Exception e) {
            System.out.println("User getName error: " + e.getMessage());
            return "";
        }
    }

    public String getEmail() {
        try {
            return email;
        } catch (Exception e) {
            System.out.println("User getEmail error: " + e.getMessage());
            return "";
        }
    }

    public List<Booking> getBookings() {
        try {
            return bookings;
        } catch (Exception e) {
            System.out.println("User getBookings error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public void displayInfo() {
        try {
            System.out.println("Name is: " + name);
            System.out.println("UserID is: " + UserID);
            System.out.println("Email is: " + email);
        } catch (Exception e) {
            System.out.println("User displayInfo error: " + e.getMessage());
        }
    }

    public void CreateBooking(Booking b) {
        try {
            if (b == null || b.getSeat() == null) {
                throw new IllegalArgumentException("Booking or seat cannot be null.");
            }
            if (bookings.contains(b)) {
                throw new IllegalStateException("Booking is already added.");
            }

            b.setStatus(true);
            b.getSeat().isAvailable = false;
            b.calculatePrice();
            bookings.add(b);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("User CreateBooking error: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("User CreateBooking unexpected error: " + e.getMessage());
        }
    }

    public void Cancel(Booking b) {
        try {
            if (b == null) {
                throw new IllegalArgumentException("Booking cannot be null.");
            }
            if (!bookings.contains(b)) {
                throw new IllegalStateException("Booking not found in user's bookings.");
            }

            if (b.isStatus()) {
                b.cancel();
            }
            bookings.remove(b);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("User Cancel error: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("User Cancel unexpected error: " + e.getMessage());
        }
    }
}