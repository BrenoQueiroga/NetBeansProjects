/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package q3.homework4;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class Q3Homework4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // // used to read input from keyboard

        int validWords = 0; // // counts how many valid words we've accepted
        int longWords = 0;  // // counts words longer than 8 letters

        while (validWords < 10) { // // must collect exactly 10 valid words
            System.out.print("Enter word " + (validWords + 1) + ": ");
            String word = sc.nextLine().trim(); // // read entire line, remove outer spaces

            if (word.contains(" ")) { // // invalid if space exists anywhere in word
                System.out.println("Error: Word cannot contain spaces.");
                continue; // // do NOT increment validWords
            }
                
            if (!word.matches("[a-zA-Z]+")) { // // invalid if space exists anywhere in word
                System.out.println("Error: Word must be letters only dumbass.");
                continue; // // do NOT increment validWords
            }

            validWords++; // // valid word accepted

            if (word.length() > 8) { // // checks if longer than 8 characters
                longWords++; // // count it
            }
        }

        System.out.println("Words with more than 8 letters: " + longWords); // // output total
    }
}
