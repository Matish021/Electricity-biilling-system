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
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PayBill extends JFrame implements ActionListener {
    Choice cmonth; JButton pay; String meter;
    PayBill(String meter) {
        this.meter = meter; setSize(500, 300); setLayout(null);
        add(new JLabel("Select Month")).setBounds(30, 50, 100, 20);
        cmonth = new Choice();
        String[] m = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        for(String s : m) cmonth.add(s); cmonth.setBounds(150, 50, 150, 20); add(cmonth);
        pay = new JButton("Pay Bill"); pay.setBounds(150, 150, 100, 25); pay.addActionListener(this); add(pay);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            String query = "update bill set status = 'Paid' where meter_no = ? and month = ? and status = 'Unpaid'";
            PreparedStatement pstmt = c.c.prepareStatement(query);
            pstmt.setString(1, meter); pstmt.setString(2, cmonth.getSelectedItem());
            if(pstmt.executeUpdate() > 0) JOptionPane.showMessageDialog(null, "Paid Successfully");
            else JOptionPane.showMessageDialog(null, "No unpaid bill found for this month");
        } catch(Exception e) { e.printStackTrace(); }
    }
}