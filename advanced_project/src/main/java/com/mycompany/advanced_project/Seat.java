/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
public abstract class Seat {
    protected int seatNumber;
    protected boolean isAvailable ;
    protected final double SeatPrice =1000;
    
   Seat (int seatNumber ,boolean isAvailable){
       this.seatNumber = seatNumber;
       this.isAvailable = isAvailable ;
       
   }
    public abstract int getNumber();
    public abstract boolean getisAvailable();
    public abstract double getPrice();
    
    
}
