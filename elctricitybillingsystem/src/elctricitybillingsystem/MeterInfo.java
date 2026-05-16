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

public class MeterInfo extends JFrame implements ActionListener {
    Choice cloc, ctype, cphase, cbill;
    JButton submit;
    String meter;

    public MeterInfo(String meter) {
        this.meter = meter;
        setSize(700, 500);
        setLocation(400, 200);
        setLayout(new GridLayout(6, 2, 20, 20));
       ((JPanel)getContentPane()).setBorder(new javax.swing.border.EmptyBorder(50, 50, 50, 50));
        getContentPane().setBackground(Color.WHITE);

        add(new JLabel("Meter Number: " + meter)); add(new JLabel(""));
        
        add(new JLabel("Location"));
        cloc = new Choice(); cloc.add("Outside"); cloc.add("Inside"); add(cloc);
        
        add(new JLabel("Meter Type"));
        ctype = new Choice(); ctype.add("Electric Meter"); ctype.add("Solar Meter"); add(ctype);
        
        add(new JLabel("Phase Code"));
        cphase = new Choice(); cphase.add("011"); cphase.add("022"); add(cphase);
        
        add(new JLabel("Bill Type"));
        cbill = new Choice(); cbill.add("Normal"); cbill.add("Industrial"); add(cbill);
        
        submit = new JButton("Submit");
        submit.addActionListener(this);
        add(submit);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            String query = "insert into meter_info values(?, ?, ?, ?, ?)";
            PreparedStatement pstmt = c.c.prepareStatement(query);
            pstmt.setString(1, meter);
            pstmt.setString(2, cloc.getSelectedItem());
            pstmt.setString(3, ctype.getSelectedItem());
            pstmt.setString(4, cphase.getSelectedItem());
            pstmt.setString(5, cbill.getSelectedItem());
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Meter Information Added Successfully");
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}