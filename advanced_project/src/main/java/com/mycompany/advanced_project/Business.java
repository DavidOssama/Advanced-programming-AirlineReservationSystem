/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
public class Business extends Seat{
           protected int seatNumber;;
    protected boolean isAvailable ;
    protected double price;
     Business(int seatNumber , boolean isAvailable ){
     super(seatNumber , isAvailable );
     
     }
    
    

    public int getNumber(){
        return seatNumber;
    }
    public boolean getisAvailable (){
        return isAvailable ;
    }
    
        public double getPrice(){
        price = super.SeatPrice * 1.5 ;
        return price;
    }
    
}
