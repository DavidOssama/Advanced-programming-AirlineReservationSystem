/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.airline;
import java.util.ArrayList;
import java.util.List;
import interfaces.Displayable;

/**
 *
 * @author Andrew
 */
public class Airline implements Displayable {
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
