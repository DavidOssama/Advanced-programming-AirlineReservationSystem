/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
public class Booking implements Cancellable, Display {

    private static int current_bookingID = 0;
    private int bookingID;
    private String bookingDate;
    private double totalPrice;
    private boolean status;
    private Seat seat;

    public Booking(String bookingDate, Seat seat) {
        try {
            if (bookingDate == null || bookingDate.trim().isEmpty()) {
                throw new IllegalArgumentException("Booking date cannot be empty!");
            }
            if (seat == null) {
                throw new IllegalArgumentException("Seat cannot be null!");
            }
            if (!seat.getisAvailable()) {
                throw new IllegalStateException("Seat " + seat.getNumber() + " is already booked!");
            }

            this.bookingID = ++current_bookingID;
            this.bookingDate = bookingDate.trim();
            this.seat = seat;
            this.totalPrice = seat.getPrice();
            seat.isAvailable = false;
            this.status = true;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Booking constructor error: " + e.getMessage());
            throw e;
        }
    }

public static int getCurrent_bookingID() {
        try {
            return current_bookingID;
        } catch (Exception e) {
            System.out.println("Booking getCurrent_bookingID error: " + e.getMessage());
            return 0;
        }
    }

    public int getBookingID() {
        try {
            return bookingID;
        } catch (Exception e) {
            System.out.println("Booking getBookingID error: " + e.getMessage());
            return 0;
        }
    }

    public String getBookingDate() {
        try {
            if (bookingDate == null) {
                throw new IllegalStateException("Booking date is not initialized.");
            }
            return bookingDate;
        } catch (IllegalStateException e) {
            System.out.println("Booking getBookingDate error: " + e.getMessage());
            return "";
        }
    }

    public double getTotalPrice() {
        try {
            return totalPrice;
        } catch (Exception e) {
            System.out.println("Booking getTotalPrice error: " + e.getMessage());
            return 0.0;
        }
    }

    public boolean isStatus() {
        try {
            return status;
        } catch (Exception e) {
            System.out.println("Booking isStatus error: " + e.getMessage());
            return false;
        }
    }

    public Seat getSeat() {
        try {
            if (seat == null) {
                throw new IllegalStateException("Seat is not initialized.");
            }
            return seat;
        } catch (IllegalStateException e) {
            System.out.println("Booking getSeat error: " + e.getMessage());
            return null;
        }
    }

    public static void setCurrent_bookingID(int current_bookingID) {
        try {
            if (current_bookingID < 0) {
                throw new IllegalArgumentException("Current booking ID cannot be negative!");
            }
            Booking.current_bookingID = current_bookingID;
        } catch (IllegalArgumentException e) {
            System.out.println("Booking setCurrent_bookingID error: " + e.getMessage());
            throw e;
        }
    }

    public void setBookingID(int bookingID) {
        try {
            if (bookingID <= 0) {
                throw new IllegalArgumentException("Booking ID must be positive!");
            }
            this.bookingID = bookingID;
        } catch (IllegalArgumentException e) {
            System.out.println("Booking setBookingID error: " + e.getMessage());
            throw e;
        }
    }

    public void setBookingDate(String bookingDate) {
        try {
            if (bookingDate == null || bookingDate.trim().isEmpty()) {
                throw new IllegalArgumentException("Booking date cannot be empty!");
            }
            this.bookingDate = bookingDate.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Booking setBookingDate error: " + e.getMessage());
            throw e;
        }
    }

    public void setTotalPrice(double totalPrice) {
        try {
            if (totalPrice < 0) {
                throw new IllegalArgumentException("Total price cannot be negative!");
            }
            this.totalPrice = totalPrice;
        } catch (IllegalArgumentException e) {
            System.out.println("Booking setTotalPrice error: " + e.getMessage());
            throw e;
        }
    }

    public void setStatus(boolean status) {
        try {
            this.status = status;
        } catch (Exception e) {
            System.out.println("Booking setStatus error: " + e.getMessage());
        }
    }

    public void setSeat(Seat seat) {
        try {
            if (seat == null) {
                throw new IllegalArgumentException("Seat cannot be null!");
            }
            if (!seat.getisAvailable()) {
                throw new IllegalStateException("Seat " + seat.getNumber() + " is already booked!");
            }
            this.seat = seat;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Booking setSeat error: " + e.getMessage());
            throw e;
        }
    }


    public double calculatePrice() {
        try {
            if (seat == null) {
                throw new IllegalStateException("No seat associated with booking #" + bookingID);
            }
            this.totalPrice = seat.getPrice();
            return this.totalPrice;
        } catch (Exception e) {
            System.out.println("Booking calculatePrice error: " + e.getMessage());
            return this.totalPrice;
        }

    }

  
    

    @Override
    public void displayInfo() {
        try {
            System.out.println("Booking ID : " + bookingID);
            System.out.println("Booking Date : " + bookingDate);
            System.out.println("Booking Status : " + status);
            System.out.println("Total Price : " + totalPrice);
        } catch (Exception e) {
            System.out.println("Booking displayInfo error: " + e.getMessage());
        }
    }

    @Override
    public void cancel() {
        try {
            if (!status) {
                throw new IllegalStateException("Booking #" + bookingID + " is already cancelled!");
            }
            this.status = false;
            if (seat != null) {
                seat.isAvailable = true;
            }
        } catch (IllegalStateException e) {
            System.out.println("Booking cancel error: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("Booking cancel unexpected error: " + e.getMessage());
        }
    }
}
