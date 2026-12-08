/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.user;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Andrew
 */
import interfaces.Displayable;
import interfaces.Cancellable;

public class User implements Displayable {
    private int UserID;
    private String name;
    private String email;
    private List<Booking> bookings;
    
    public User(int UserID,String name,String email){
        
        if(UserID <=0){
            throw new IllegalArgumentException("phoneNumber cannot be zero or negative!");
        }
        
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }

        for (int i = 0; i < name.length(); i++) {
            char n = name.charAt(i);

            if (!Character.isLetter(n) && n != ' ') {
                throw new IllegalArgumentException("Name can only contain letters!");
            }
        }
        
        if(email == null || email.length()==0){
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        if (!email.contains("@gmail") ) {
            throw new IllegalArgumentException("Invalid email format");
        }
        
        this.UserID=UserID;
        this.email=email;
        this.name=name;
        this.bookings = new ArrayList<>();
    }
    
    @Override
    public void displayInfo(){
        System.out.println("name is: "+name);
        System.out.println("UserID is: "+UserID);
        System.out.println("Email is: "+email);
    }
    
    public void CreateBooking(Booking b){
        /*
        if (b == null || b.getBookedSeat() == null ) {
            throw new IllegalArgumentException("Booking or seat cannot be null.");
        }
        if(!b.getBookedSeat().isAvailable){
            throw new IllegalStateException("Seat is already booked.");    
        }
        */

        b.calculatePrice();
        //b.setStatus(true);
        //b.getBookedSeat().isAvailable = false;
        bookings.add(b);        
    }
    
    public void Cancel(Booking b) {
        if (b == null) {
            throw new IllegalArgumentException("Booking cannot be null.");
        }

        /*b.setStatus(false);
        if (b.getBookedSeat() != null) {
            b.getBookedSeat().isAvailable = true;
        }*/
        bookings.remove(b);
    }    
}
