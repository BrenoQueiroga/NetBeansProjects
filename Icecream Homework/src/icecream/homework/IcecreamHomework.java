/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package icecream.homework;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class IcecreamHomework {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                 // This will be the user input for the choice
        Scanner icecream = new Scanner(System.in);
        int choice; // This will be used to memorize user choice of icecream
        
        try {
            // This will show the Ice-Cream menu and options
            System.out.println("Ice-Cream Menu - Flavours:");
            System.out.println("1) Raspberry");
            System.out.println("2) Chocolate");
            System.out.println("3) Vanilla");
            System.out.print("Which flavour do you want: 1, 2 or 3 ? ");
            
            // Read which icecream the user wants due the Scanner
            choice = icecream.nextInt();
            
            // Logical analysis according the user input vs available options
            if (choice == 1) {
                System.out.println("Thank you. Enjoy your Raspberry Ice-Cream!");
            } else if (choice == 2) {
                System.out.println("Thank you. Enjoy your Chocolate Ice-Cream!");
            } else if (choice == 3) {
                System.out.println("Thank you. Enjoy your Vanilla Ice-Cream!");
            } else {
                // Indicates when the option is invalid (not 1, 2, or 3)
                System.out.println("Error! Invalid choice!!!");
            }
            
        } catch (Exception e) {
            // Indicates when the option mismatch (due letters instead of numbers per example)
            System.out.println("Error! Invalid option!!!");
        }
        
        // Close Scanner as a good habit
        icecream.close();
    }
}
