/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercise30sep2;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class Exercise30sep2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);
        System.out.println("Please type the color of the traffic lights");
        
        String color = userinput.nextLine();
        
        if (color.equalsIgnoreCase("red")){
               System.out.println("Brake! Don`t cross it, you will get a ticket!");
        }
        else if (color.equalsIgnoreCase("yellow")){
               System.out.println("Careful your moron, slow down!");
        }
        else if (color.equalsIgnoreCase("green")){
               System.out.println("Go ahead my man, to infinity and beyond!");
        }
        else
        {
            System.out.println("Nah bro, thats not a valid color!");
        }
                userinput.close();}
}