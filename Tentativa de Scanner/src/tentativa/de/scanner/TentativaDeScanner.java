/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tentativa.de.scanner;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class TentativaDeScanner {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner myKB = new Scanner(System.in);
                  
        int number = 0;
        
        try {
            
            System.out.println("Please enter a number");
            number = myKB.nextInt ();
            
            System.out.println("The square of " + number + " is " + (number * number) );
        }
        catch (Exception e){
            
            System.out.println("That was not a number!");
        }
        
    }
    
}
