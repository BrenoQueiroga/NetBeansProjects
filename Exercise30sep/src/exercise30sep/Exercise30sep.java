/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercise30sep;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class Exercise30sep {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);

        System.out.println("Please type a number of your choice");
        int num = userinput.nextInt();
        
        if (num<=100){
               System.out.println("Perfect");
        }
        else
        {
            System.out.println("Nah bro, your number is too big!");
        
        }
        // TODO code application logic here
    }
    
}
