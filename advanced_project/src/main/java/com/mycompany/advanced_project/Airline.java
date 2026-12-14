 
/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanced_project;

/**
 *
 * @author David
 */
import java.util.ArrayList;
import java.util.List;



public class Airline implements Display {
    private int airlineID;
    private String name;
    //private List<Flight> flights;

    public Airline(int airlineID,String name){
        if(airlineID <=0){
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
        this.airlineID=airlineID;
        this.name=name;
        //this.flights= new ArrayList<>();
        
    }
    
    @Override
    public void displayInfo(){
        
    }

}
