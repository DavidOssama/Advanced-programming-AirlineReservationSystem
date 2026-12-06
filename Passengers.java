/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.passengers;

/**
 *
 * @author Andrew
 */
public class Passengers {
    private String name;
    private String passportID;
    private String phoneNumber;
    
    public Passengers(){
        
    }
    public Passengers(String name,String passportID,String phoneNumber){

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
            
        if(phoneNumber == null || phoneNumber.length()==0){
            throw new IllegalArgumentException("phoneNumber cannot be empty!");
        }
        
        for(int j=0; j < phoneNumber.length(); j++){
            char p = phoneNumber.charAt(j);
            if(!Character.isDigit(p) && p != ' '){
                throw new IllegalArgumentException("Phone Number can only contain digits!");
            }    
        }
        this.name = name;
        this.passportID = passportID;
        this.phoneNumber = phoneNumber;
    }
    
    public String getName(){
        return name;
    }
    public String getPassportID(){
        return passportID;
    }
    public String getPhoneNumber(){
        return phoneNumber;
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

    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber == null || phoneNumber.length() == 0){
            throw new IllegalArgumentException("phoneNumber cannot be empty!");
        }
        
        for(int j = 0; j < phoneNumber.length(); j++){
            char p = phoneNumber.charAt(j);
            if(!Character.isDigit(p) && p != ' '){
                throw new IllegalArgumentException("Phone Number can only contain digits!");
            }    
        }
        this.phoneNumber = phoneNumber;
    }
}

