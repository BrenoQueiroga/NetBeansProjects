/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex.password.lockout;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class ExPasswordLockout {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        final String CORRECT_PASSWORD = "S3cr3t!"; // // the "correct" password to check against - replace as needed
        final int MAX_ATTEMPTS = 5;                // // maximum attempts allowed

        Scanner sc = new Scanner(System.in);       // // scanner to read user input from console

        int attemptsLeft = MAX_ATTEMPTS;           // // initialize attempts counter

        while (attemptsLeft > 0) {                 // // loop while user still has attempts
            System.out.println("You have " + attemptsLeft + " attempt" + (attemptsLeft == 1 ? "" : "s") + " left."); 
            // // inform user of remaining attempts (singular/plural formatting included)

            System.out.print("Enter password: ");
            String input = sc.nextLine();          // // read the password attempt from user

            if (input.equals(CORRECT_PASSWORD)) {  // // exact match check (case-sensitive)
                System.out.println("Access granted"); // // success message
                return;                            // // terminate program immediately on success
            } else {
                attemptsLeft--;                    // // decrement remaining attempts after a failed try
                if (attemptsLeft == 0) {           // // if no attempts remain after decrement
                    System.out.println("Access denied. You are now locked out of the system");
                    // // final message when user is locked out
                } else {
                    System.out.println("Incorrect password. Try again."); 
                    // // brief feedback but still shows attempts left at top of next loop iteration
                }
            }
        }

        sc.close();                                // // close Scanner to free system resources
    }
}
