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

public class CalculateBill extends JFrame implements ActionListener {
    JTextField tfunits; Choice cmeterno, cmonth; JButton sub;
    CalculateBill() {
        setSize(500, 400); setLayout(new GridLayout(5, 2, 20, 20));
        ((JPanel)getContentPane()).setBorder(new javax.swing.border.EmptyBorder(50, 50, 50, 50));
        add(new JLabel("Meter Number")); cmeterno = new Choice();
        try {
            Conn c = new Conn(); ResultSet rs = c.s.executeQuery("select * from customer");
            while(rs.next()) cmeterno.add(rs.getString("meter_no"));
        } catch(Exception e) {}
        add(cmeterno);
        add(new JLabel("Units Consumed")); tfunits = new JTextField(); add(tfunits);
        add(new JLabel("Month")); cmonth = new Choice();
        String[] m = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        for(String s : m) cmonth.add(s); add(cmonth);
        sub = new JButton("Submit"); sub.addActionListener(this); add(sub);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        try {
            double units = Double.parseDouble(tfunits.getText());
            Conn c = new Conn(); ResultSet rs = c.s.executeQuery("select * from tax");
            double total = 0;
            if(rs.next()){
                if(units<=50) total = units*rs.getDouble(1);
                else if(units<=100) total = (50*rs.getDouble(1)) + ((units-50)*rs.getDouble(2));
                else total = (50*rs.getDouble(1)) + (50*rs.getDouble(2)) + ((units-100)*rs.getDouble(3));
                total += rs.getDouble(5);
            }
            PreparedStatement ps = c.c.prepareStatement("insert into bill values(?, ?, ?, ?, 'Unpaid')");
            ps.setString(1, cmeterno.getSelectedItem()); ps.setString(2, cmonth.getSelectedItem());
            ps.setDouble(3, units); ps.setDouble(4, total); ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Bill Generated: " + total + " ETB");
        } catch(Exception e) { e.printStackTrace(); }
    }
}