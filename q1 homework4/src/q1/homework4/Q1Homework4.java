/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package q1.homework4;
import java.util.Scanner;
/**
 *
 * @author breno
 */
public class Q1Homework4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // // needed to read user input

        while (true) { // // loop until valid input is received
            System.out.print("Enter your initials: ");
            String initials = sc.nextLine().trim(); // // read whole line and remove leading/trailing spaces

            if (!initials.matches("[a-zA-Z]+")) { // // regex checks ONLY letters allowed
                System.out.println("Error: Only letters allowed.");
                continue; // // re-asks user
            }

            if (initials.length() != 2) { // // ensures exactly two letters
                System.out.println("Error: You must enter exactly TWO letters.");
                continue;
            }

            // // prints the two letters with the word "super" in between
            System.out.println(initials.charAt(0) + " super " + initials.charAt(1));
            break; // // exit loop because input is valid
        }
    }
}

    