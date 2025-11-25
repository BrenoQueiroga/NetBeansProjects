
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author breno
 */
public class Myscannerpractice {
    
    Scanner myKB = new Scanner(System.in);
            
            int number = 0;
            
    try {
            System.out.println("Please enter a number");
            number = myKB.nextInt();
            
            System.out.println("The square of" + number + "is" + (number * number) );
        }
    catch (Exception e) {
            System.out.println("That was not a number");
}    
}
            
    

