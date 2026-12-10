/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
public class Booking {
    private static int  current_bookingID =0 ;
    private  int  bookingID ;
    private String bookingDate;
    private double totalPrice;
    private boolean status ; 
    private Seat seat;
    
    
    Booking ( String bookingDate, Seat seat){
        bookingID = current_bookingID += 1 ;
        this.bookingDate =bookingDate;
        this.totalPrice = seat.getPrice();
        this.status = true ;
        
    }
    
    double calculatePrice (){
        
        return totalPrice ;
    }
    
    
   void display(){
       System.out.println("booking ID : " + bookingID );
       System.out.println("booking date : " + bookingDate );
       System.out.println("booking Status : " + status );
      
       
   } 
    
   
}
