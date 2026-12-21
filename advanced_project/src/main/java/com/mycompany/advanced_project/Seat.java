/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

public abstract class Seat {
    protected String seatNumber;
    protected boolean isAvailable = true;
    protected double price;

    public Seat(String seatNumber, boolean isAvailable) {
        try {
            if (seatNumber == null || seatNumber.isBlank()) {
                throw new IllegalArgumentException("Seat number cannot be null or blank.");
            }
            this.seatNumber = seatNumber.trim();
            this.isAvailable = isAvailable;
        } catch (IllegalArgumentException e) {
            System.out.println("Seat constructor error: " + e.getMessage());
            throw e;
        }
    }

    public abstract String getNumber();
    public abstract boolean getisAvailable();
    public abstract double getPrice();
}
