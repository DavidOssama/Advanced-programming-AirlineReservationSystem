/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.advanced_project;

/**
 *
<<<<<<< HEAD
 * @author David
=======
 * @author Andrew
>>>>>>> origin/Andrew
 */
public class Advanced_project {

    public static void main(String[] args) {

        System.out.println("thanks for your reservation");
        Economy e1  = new Economy(1, true ); 
        System.out.println("you have reserved an Economy seat,its price: ");
        
       System.out.println(e1.getPrice());
        Business b1  = new Business(1, true ); 
        System.out.println("you have reserved a business seat, its price: ");
        System.out.println(b1.getPrice());
        
        Booking B1 = new Booking("saturday",b1);
        B1.display();
        Booking B2 = new Booking("thursday",e1);
        B2.display();
        
        

    }
}
