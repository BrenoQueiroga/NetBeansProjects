/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package q2.homework4;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class Q2Homework4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in); // // needed for user input

        while (true) { // // keep asking until they get it right
            System.out.print("Enter your boarding pass number: ");
            String bp = sc.nextLine().trim(); // // reads input and removes extra spaces

            if (bp.length() != 10 && bp.length() != 11) { // // length MUST be 10 or 11
                System.out.println("Error: Boarding pass must be 10 or 11 characters.");
                continue;
            }

            String prefix = bp.substring(0, 2).toUpperCase(); // // extracts first 2 chars, ignores case
            String rest = bp.substring(2); // // everything after first two letters

            if (!prefix.equals("EI") && !prefix.equals("FR")) { // // only EI or FR allowed
                System.out.println("Error: Must start with EI or FR.");
                continue;
            }

            if (!rest.substring(0, rest.length() - 2).matches("[0-9]+")) { 
                // // all characters EXCEPT last two must be numbers
                System.out.println("Error: Characters after prefix must be digits.");
                continue;
            }

            if (!rest.endsWith("22")) { // // last two characters MUST be "22"
                System.out.println("Error: Boarding pass must end with 22.");
                continue;
            }

            System.out.println("Clear to board. Have a nice trip!"); // // success message
            break; // // exit loop because valid data received
        }
    }
    
}
