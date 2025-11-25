/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package whatismynumber;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class WhatIsMyNumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner numbers = new Scanner(System.in);

        System.out.println("What is your first number?");
        int num1 = numbers.nextInt();

        System.out.println("What is your second number?");
        int num2 = numbers.nextInt();

        int sum = num1 + num2;

        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum + ".");
        
        numbers.close();
    }
    
}
