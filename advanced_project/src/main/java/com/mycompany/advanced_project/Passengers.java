/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.advanced_project;


/**
 *
 * @author Andrew
 */




public class Passengers extends User {
    private String passportID;
    private String phoneNumber;

    public Passengers(int userID, String name, String email, String passportID, String phoneNumber) {
        super(userID, name, email);
        try {
            if (passportID == null || passportID.trim().isEmpty()) {
                throw new IllegalArgumentException("Passport ID cannot be empty!");
            }
            for (int k = 0; k < passportID.length(); k++) {
                char d = passportID.charAt(k);
                if (!Character.isLetterOrDigit(d) && d != ' ') {
                    throw new IllegalArgumentException("Passport ID can only contain letters and numbers!");
                }
            }

            if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Phone number cannot be empty!");
            }

            this.passportID = passportID.trim();
            this.phoneNumber = phoneNumber.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Passenger constructor error: " + e.getMessage());
            throw e;
        }
    }

    public String getPassportID() {
        try {
            return passportID;
        } catch (Exception e) {
            System.out.println("Passenger getPassportID error: " + e.getMessage());
            return "";
        }
    }

    public void setPassportID(String passportID) {
        try {
            if (passportID == null || passportID.trim().isEmpty()) {
                throw new IllegalArgumentException("Passport ID cannot be empty!");
            }
            for (int k = 0; k < passportID.length(); k++) {
                char d = passportID.charAt(k);
                if (!Character.isLetterOrDigit(d) && d != ' ') {
                    throw new IllegalArgumentException("Passport ID can only contain letters and numbers!");
                }
            }
            this.passportID = passportID.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Passenger setPassportID error: " + e.getMessage());
            throw e;
        }
    }

    public String getPhoneNumber() {
        try {
            return phoneNumber;
        } catch (Exception e) {
            System.out.println("Passenger getPhoneNumber error: " + e.getMessage());
            return "";
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        try {
            if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Phone number cannot be empty!");
            }
            this.phoneNumber = phoneNumber.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("Passenger setPhoneNumber error: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public void displayInfo() {
        try {
            super.displayInfo();
            System.out.println("PassportID is: " + passportID);
            System.out.println("Phone Number is: " + phoneNumber);
        } catch (Exception e) {
            System.out.println("Passenger displayInfo error: " + e.getMessage());
        }
    }
}

