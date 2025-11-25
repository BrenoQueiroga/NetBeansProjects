/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package in.pkgclass.test.pkg2;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class InClassTest2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // scanner to get user input
        String[] words = new String[20];     // where we are going to store the 20 words

        collectedWords(sc, words);           // fill the list with valid words (just letters)
        myMenu(sc, words);                   // show menu and valid options

        sc.close();
    }
    // ----------- Configuring the word collector to collect only valid input ---------------
    public static void collectedWords (Scanner sc, String[] words) {
         for (int i = 0; i < words.length; ) {        // i only increments when input is valid - it shows the word order
            System.out.print("Enter word " + (i + 1) + ": ");
            String w = sc.nextLine().trim();          // trim to remove any spaces before of after the word

            if (w.contains(" ") || !w.matches("[a-zA-Z]+")) {  
                // // this line will reject invalid input (spaces, numbers, multiple words)
                System.out.println("Error: Please enter ONE word using letters only.");
            } else {
                words[i] = w;     // // store valid word in the list to be shown
                i++;              // // move to the next slot to collect the next word
            }
        }
    }
// ---------------------------- Loop Menu -------------------------------
    public static void myMenu(Scanner sc, String[] words) { //creation of the menu with the valid options

        while (true) {
            System.out.println("\n =-=-=-=-= MENU =-=-=-=-=-=");
            System.out.println("1 - How many words BEGIN with 'CA'");
            System.out.println("2 - What word had the least characters?");
            System.out.println("3 - How many words contain 'X' or 'Z'");
            System.out.println("4 - Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {
                System.out.println("Words starting with CA: " + countStartsWithCA(words)); //variable used to follow the logic below for checking start of the words
            }
            else if (choice.equals("2")) {
                System.out.println("Shortest word: " + findShortest(words)); // This one will be used to check among the other words which has less characters through the "lenght" on the string
            }
            else if (choice.equals("3")) {
                System.out.println("Words containing X or Z: " + countXorZ(words)); //variable used to follow the logic below for checking if is there any X or Z in any of the words.
            }
            else if (choice.equals("4")) {
                System.out.println("Exiting program."); // option to finish the menu, it is not included on the redisplay xD
                break;
            }
            else {
                System.out.println("Invalid option. Please choose 1–4."); // Loop to redisplay the options of the menu
            }
        }
    }
    // Logic of Results for the first option in the menu - Words starting with CA
    public static int countStartsWithCA(String[] words) {
        int count = 0;

        for (String w : words) {
            if (w.length() >= 2 && w.substring(0, 2).equalsIgnoreCase("CA")) {
                count++;
            } 
        }

        return count; //this will check if the first two letters starts with CA or ca Ignoring Case Sensitive, then it will count
    }
    // Logic of Results for the second option in the menu - To find the shortest valid word
    public static String findShortest(String[] words) {
        String shortest = words[0];

        for (String w : words) {
            if (w.length() < shortest.length()) {
                shortest = w;
            }
        }

        return shortest; //this will show us which is the shortest word based on the lenght on the string created above
    }
    // Logic of Results for the third option in the menu - Words that contains Z or X
     public static int countXorZ(String[] words) {
        int count = 0;

        for (String w : words) {
            String lower = w.toLowerCase();
            if (lower.contains("x") || lower.contains("z")) {
                count++;
            }
        }

        return count; //this will check if is there any Z or X letters Ignoring case sensitive, then it will count.
    }
}


