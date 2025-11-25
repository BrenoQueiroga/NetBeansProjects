/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swapper;

/**
 *
 * @author kheal
 */
public class Swapper {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int num1 = 1234;
        int num2 = 8954;
        
        System.out.println("num1 is " + num1);
        System.out.println("num2 is " + num2);
        
        int temp; // an extra variable to remember a value
        
        temp = num1; //store num1 somewhere else to remember it
        num1 = num2;
        num2 = temp;    //retrieve the number I stored
        System.out.println("***MAGIC *****");
        System.out.println("num1 is " + num1);
        System.out.println("num2 is " + num2);
        

        
        
    }
    
}
