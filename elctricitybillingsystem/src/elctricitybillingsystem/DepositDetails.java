/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package elctricitybillingsystem;

/**
 *
 * @author hp
 */


import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class DepositDetails extends JFrame {
    public DepositDetails() {
        super("Billing & Deposit Oversight");
        setSize(700, 500);
        setLocation(400, 150);
        
        JTable table = new JTable();
        try {
            Conn c = new Conn();
            String query = "SELECT * FROM bill";
            PreparedStatement pstmt = c.c.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) { e.printStackTrace(); }

        add(new JScrollPane(table));
        setVisible(true);
    }
}