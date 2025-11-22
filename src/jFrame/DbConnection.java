/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package jFrame;

import java.sql.*;

/**
 *
 * @author Pranjal Singh
 */
public class DbConnection {
    
    static Connection con = null;
    
    public static Connection getConnection(){
        
        
        try{
            Class.forName("com.mysql.jdbc.Driver");
             con =  (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/library_ms","root","");
        
        }catch(Exception e){
            System.out.print(e);
        }
        
        return con;
        
    }

    void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}       
        
   
    

