/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
public class Booking implements Cancellable , Display{
    protected static int  current_bookingID =0 ;
    protected  int  bookingID ;
    protected String bookingDate;
    protected double totalPrice;
    protected boolean status ; 
    protected Seat seat;
    
    
    Booking ( String bookingDate, Seat seat){
        bookingID = current_bookingID += 1 ;
        this.bookingDate =bookingDate;
        this.totalPrice = seat.getPrice();
        seat.isAvailable = false ;
        this.status = true ;
        
    }
    
    double calculatePrice (){
        
        return totalPrice ;
    }
    
    
    @Override
  public void displayInfo(){
       System.out.println("booking ID : " + bookingID );
       System.out.println("booking date : " + bookingDate );
       System.out.println("booking Status : " + status );
      
       
   } 
   
   public void cancel (){
       status = false;
       seat.isAvailable = true ;
   }
    
   
}
