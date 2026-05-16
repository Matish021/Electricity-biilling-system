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

public class GenerateBill extends JFrame implements ActionListener {
    Choice cmonth;
    JTextArea area;
    JButton show;
    String meter;

    public GenerateBill(String meter) {
        this.meter = meter;
        setSize(500, 700);
        setLocation(450, 50);
        setLayout(new BorderLayout());

        JPanel p = new JPanel();
        cmonth = new Choice();
        String[] m = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        for(String s : m) cmonth.add(s);
        
        show = new JButton("Generate Report");
        show.addActionListener(this);
        p.add(cmonth); p.add(show);
        
        area = new JTextArea(50, 15);
        area.setFont(new Font("Senserif", Font.PLAIN, 15));
        
        add(p, "North");
        add(new JScrollPane(area), "Center");
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            String month = cmonth.getSelectedItem();
            area.setText("\tEEU Official Bill\n\n");

            // Fetch Personal Data
            PreparedStatement ps1 = c.c.prepareStatement("SELECT * FROM customer WHERE meter_no = ?");
            ps1.setString(1, meter);
            ResultSet rs1 = ps1.executeQuery();
            if(rs1.next()) {
                area.append("Name: " + rs1.getString("name") + "\nMeter: " + meter + "\nAddress: " + rs1.getString("address") + "\n");
                area.append("------------------------------------------\n");
            }

            // Fetch Billing Data
            PreparedStatement ps2 = c.c.prepareStatement("SELECT * FROM bill WHERE meter_no = ? AND month = ?");
            ps2.setString(1, meter);
            ps2.setString(2, month);
            ResultSet rs2 = ps2.executeQuery();
            if(rs2.next()) {
                area.append("Month: " + month + "\nUnits: " + rs2.getString("units") + "\nTotal: " + rs2.getString("total_amount") + " ETB\n");
                area.append("Status: " + rs2.getString("status") + "\n");
            } else {
                area.append("\nNo bill recorded for this month.");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}