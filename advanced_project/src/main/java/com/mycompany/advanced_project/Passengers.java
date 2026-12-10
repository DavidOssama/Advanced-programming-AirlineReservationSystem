/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.passengers;

/**
 *
 * @author Andrew
 */
import interfaces.Displayable;



public class Passengers implements Displayable {
    private int passengerID;
    private String name;
    private String passportID;
    private String email;
    
    public Passengers(){
        
    }
    public Passengers(String name,String passportID,String phoneNumber,int passengerID,String email){

        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }

        for (int i = 0; i < name.length(); i++) {
            char n = name.charAt(i);

            if (!Character.isLetter(n) && n != ' ') {
                throw new IllegalArgumentException("Name can only contain letters!");
            }
        }

        if (passportID == null || passportID.length() == 0 ) {
            throw new IllegalArgumentException("Passport ID cannot be empty!");
        }
        
        for(int k=0; k < passportID.length();k++){
            char d = passportID.charAt(k); 
            if(!Character.isLetterOrDigit(d) && d != ' '){
                throw new IllegalArgumentException("Passport ID can only contain letters and Numbers!");  
            }
        } 
            
        if(passengerID <=0){
            throw new IllegalArgumentException("phoneNumber cannot be zero or negative!");
        }
               
        if(email == null || email.length()==0){
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        if (!email.contains("@gmail") ) {
            throw new IllegalArgumentException("Invalid email format");
        }     
        
        this.name = name;
        this.passportID = passportID;
        this.passengerID = passengerID;
        this.email=email;
        
    }
    
    public String getName(){
        return name;
    }
    public String getPassportID(){
        return passportID;
    }
    public int getPassengerID(){
        return passengerID;
    }
    public String getEmail(){
        return email;
    }
    
    public void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }

        for (int i = 0; i < name.length(); i++) {
            char n = name.charAt(i);

            if (!Character.isLetter(n) && n != ' ') {
                throw new IllegalArgumentException("Name can only contain letters!");
            }
        }
        this.name = name;
    }

    public void setPassportID(String passportID) {
        if (passportID == null || passportID.length() == 0 ) {
            throw new IllegalArgumentException("Passport ID cannot be empty!");
        }
        
        for(int k = 0; k < passportID.length(); k++){
            char d = passportID.charAt(k); 
            if(!Character.isLetterOrDigit(d) && d != ' '){
                throw new IllegalArgumentException("Passport ID can only contain letters and Numbers!");  
            }
        } 
        this.passportID = passportID;
    }

    public void setPassengerID(int passengerID) {
        if(passengerID <= 0){
            throw new IllegalArgumentException("PassengerID cannot be zero or negative!");
        }
        this.passengerID=passengerID;
    }
    
    public void setEmail(String email){
            if(email == null || email.length()==0){
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        if (!email.contains("@gmail") ) {
            throw new IllegalArgumentException("Invalid email format");
        } 
        
    }
    @Override
    public void displayInfo(){
        System.out.println("name is: "+name);
        System.out.println("PassengerID is: "+passengerID);
        System.out.println("PassportID is: "+passportID);
        System.out.println("Email is: "+email);
    }
}

