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

public class BillDetails extends JFrame {
    public BillDetails(String meter) {
        super("My Payment History");
        setSize(700, 650);
        setLocation(400, 100);
        
        JTable table = new JTable();
        try {
            Conn c = new Conn();
            String query = "SELECT * FROM bill WHERE meter_no = ?";
            PreparedStatement pstmt = c.c.prepareStatement(query);
            pstmt.setString(1, meter);
            ResultSet rs = pstmt.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) { e.printStackTrace(); }

        add(new JScrollPane(table));
        setVisible(true);
    }
}