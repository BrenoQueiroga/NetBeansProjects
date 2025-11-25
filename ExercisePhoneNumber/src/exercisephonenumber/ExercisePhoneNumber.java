/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercisephonenumber;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class ExercisePhoneNumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String pnumber = "";
        Scanner myScanner = new Scanner(System.in);
        
        System.out.println("Please enter your Phone Number");
        
        
            pnumber = myScanner.nextLine(); // read in phone number
            pnumber = pnumber.trim(); //get rid of pointless spaces
                String firstThree = pnumber.substring(0,3); //first 3 chars
               
                if ( (firstThree.startsWith("085")) || (firstThree.startsWith("086")) || (firstThree.startsWith("087")) && (pnumber.length() == 10)) {
                   //valid 
                    System.out.println("Valid Irish mobile number");
                   } 
                   
                else {
                    //not valid
                    System.out.println("Invalid - you must have 10 digits and start with 085, 086 or 087");
                   }
        
    }
        
    }
    
    
    

