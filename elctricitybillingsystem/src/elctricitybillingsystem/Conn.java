/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package elctricitybillingsystem;

/**
 *
 * @author hp
 */

import java.sql.*;
public class Conn {
    public Connection c; public Statement s;
    public Conn() {
        try { 
            
            c = DriverManager.getConnection("jdbc:mysql:///ebs", "root", ""); 
            s = c.createStatement(); }
        catch(Exception e) { e.printStackTrace(); }
    }
}