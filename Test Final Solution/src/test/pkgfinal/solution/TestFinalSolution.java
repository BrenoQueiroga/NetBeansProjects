/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test.pkgfinal.solution;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class TestFinalSolution {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] words = new String[20];   // // simple array of 20 words

        collectWords(sc, words);           // // fill the array with valid words
        runMenu(sc, words);                // // show menu and process options

        sc.close();
    }

    // ===========================================
    // COLLECT EXACTLY 20 VALID WORDS
    // ===========================================
    public static void collectWords(Scanner sc, String[] words) {

        for (int i = 0; i < words.length; ) {        // // i only increments when input is valid
            System.out.print("Enter word " + (i + 1) + ": ");
            String w = sc.nextLine().trim();

            if (w.contains(" ") || !w.matches("[a-zA-Z]+")) {  
                // // Reject invalid input (spaces, numbers, multiple words)
                System.out.println("Error: Please enter ONE word using letters only.");
            } else {
                words[i] = w;     // // store valid word in array
                i++;              // // only move to next slot if word was valid
            }
        }
    }

    // ===========================================
    // MENU LOOP
    // ===========================================
    public static void runMenu(Scanner sc, String[] words) {

        while (true) {
            System.out.println("\n==== MENU ====");
            System.out.println("1 – How many words BEGIN with 'CA'");
            System.out.println("2 – What word had the least characters?");
            System.out.println("3 – How many words contain 'X' or 'Z'");
            System.out.println("4 – Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {
                System.out.println("Words starting with CA: " + countStartsWithCA(words));
            }
            else if (choice.equals("2")) {
                System.out.println("Shortest word: " + findShortest(words));
            }
            else if (choice.equals("3")) {
                System.out.println("Words containing X or Z: " + countXorZ(words));
            }
            else if (choice.equals("4")) {
                System.out.println("Exiting program.");
                break;
            }
            else {
                System.out.println("Invalid option. Please choose 1–4.");
            }
        }
    }

    // ===========================================
    // OPTION 1 – Count words starting with "CA"
    // ===========================================
    public static int countStartsWithCA(String[] words) {
        int count = 0;

        for (String w : words) {
            if (w.length() >= 2 && w.substring(0, 2).equalsIgnoreCase("CA")) {
                count++;
            }
        }

        return count;
    }

    // ===========================================
    // OPTION 2 – Find shortest word
    // ===========================================
    public static String findShortest(String[] words) {
        String shortest = words[0];

        for (String w : words) {
            if (w.length() < shortest.length()) {
                shortest = w;
            }
        }

        return shortest;
    }

    // ===========================================
    // OPTION 3 – Count words containing X or Z
    // ===========================================
    public static int countXorZ(String[] words) {
        int count = 0;

        for (String w : words) {
            String lower = w.toLowerCase();
            if (lower.contains("x") || lower.contains("z")) {
                count++;
            }
        }

        return count;
    }
}