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
    protected static int current_bookingID = 0;
    protected int bookingID;
    protected String bookingDate;
    protected double totalPrice;
    protected boolean status;
    protected Seat seat;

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

    public void displayBooking() {
        displayInfo();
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