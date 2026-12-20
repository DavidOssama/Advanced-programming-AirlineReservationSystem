/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */

public class Economy extends Seat {

    public Economy(String seatNumber, boolean isAvailable) {
        super(seatNumber, isAvailable);
    }

    @Override
    public String getNumber() {
        try {
            if (seatNumber == null || seatNumber.isEmpty()) {
                throw new IllegalStateException("Seat number is not initialized.");
            }
            return seatNumber;
        } catch (IllegalStateException e) {
            System.out.println("Economy getNumber error: " + e.getMessage());
            return "";
        }
    }

    @Override
    public boolean getisAvailable() {
        try {
            return isAvailable;
        } catch (Exception e) {
            System.out.println("Economy availability error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public double getPrice() {
        try {
            price = 1000.0;
            if (price <= 0) {
                throw new ArithmeticException("Invalid economy seat price.");
            }
            return price;
        } catch (ArithmeticException e) {
            System.out.println("Economy price error: " + e.getMessage());
            return 0.0;
        }
    }
}
