/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inpututilities;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class InputUtilities {

    /**
     * Prompt the user to enter some text - Must be characters only - no numbers
     * allowed If numbers are entered, display an error message and reprompt
     *
     * @param prompt - The introduction (or question) to the user
     * @return a String value that is the user's input
     */

    public String askUserForText(String prompt) {
        Scanner myKB = new Scanner(System.in);
        String userInput;

        do {
            System.out.println(prompt);
            System.out.println("You must not enter any numbers");
            userInput = myKB.nextLine();

        } while (!userInput.matches("[a-zA-Z]"));       //checking for numbers
        //input must not contain numbers - userInput must be valid
        return userInput;
    }

    public int askUserForInt(String prompt) {
        Scanner myKB = new Scanner(System.in);
        String userInput;

        do {
            System.out.println(prompt);
            System.out.println("You must not enter any numbers");
            userInput = myKB.nextLine();

        } while (userInput.matches("[0-9]"));       //checking for numbers
        //input must not contain numbers - userInput must be valid
        return Integer.parseInt(userInput);
    }

    
}
