/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dbsql.connect;

import java.sql.*;
import java.util.Scanner;

/**
 *
 * @author Camila
 */
public class DBSQLConnect {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner myKB = new Scanner(System.in);
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","pass1234!");
            System.out.println("Connection Successful");
            
            Statement stmt = con.createStatement();
        }
               
        catch (SQLException e){
            System.out.println("SQL Error --> ");
            System.out.println(e.getMessage());
            System.out.println(e.getSQLState());
        
    }
    
    
        catch (ClassNotFoundException e){
            System.out.println("Class error -->");
        }
    }
    
}
    
