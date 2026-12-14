/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
public class Manager {
    protected int managerID;
    protected String name;
    protected String email;
    protected Booking booking ; 
    protected Airline airline;

    Manager(int managerID , String name , String email){
        this.managerID = managerID ; 
        this.name = name  ;
        this.email = email ;
    
    }
    
    public void cancelBooking(Booking b){
          b.cancel();        
    }
    
    



    
    
    
}
