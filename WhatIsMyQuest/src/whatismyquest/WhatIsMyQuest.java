/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package whatismyquest;

import java.util.Scanner;

/**
 *
 * @author breno
 */
public class WhatIsMyQuest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner quest = new Scanner(System.in);
      String questt;

        System.out.println(" What is your quest?");
        questt = quest.nextLine();
        
    Scanner color = new Scanner(System.in);
      String colorr;

        System.out.println(" What is your favorite color?");
        colorr = color.nextLine();
        
        System.out.println("Ah, I see your quest is " + questt + " and your favourite color is " + colorr + ".");
    }
    
}
