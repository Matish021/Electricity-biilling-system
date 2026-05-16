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

public class UpdateInformation extends JFrame implements ActionListener {
    JTextField tfaddress;
    JLabel lblname;
    JButton update;
    String meter;

    public UpdateInformation(String meter) {
        this.meter = meter;
        setSize(500, 400);
        setLocation(450, 200);
        setLayout(null);

        add(new JLabel("Meter Number: " + meter)).setBounds(50, 50, 200, 20);
        
        add(new JLabel("Name")).setBounds(50, 100, 100, 20);
        lblname = new JLabel(""); lblname.setBounds(200, 100, 200, 20); add(lblname);

        add(new JLabel("Address")).setBounds(50, 150, 100, 20);
        tfaddress = new JTextField(); tfaddress.setBounds(200, 150, 200, 20); add(tfaddress);

        // Fetch current data
        try {
            Conn c = new Conn();
            PreparedStatement ps = c.c.prepareStatement("SELECT name, address FROM customer WHERE meter_no = ?");
            ps.setString(1, meter);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                lblname.setText(rs.getString("name"));
                tfaddress.setText(rs.getString("address"));
            }
        } catch (Exception e) { e.printStackTrace(); }

        update = new JButton("Update");
        update.setBounds(150, 250, 100, 25);
        update.addActionListener(this);
        add(update);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            PreparedStatement ps = c.c.prepareStatement("UPDATE customer SET address = ? WHERE meter_no = ?");
            ps.setString(1, tfaddress.getText());
            ps.setString(2, meter);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Details Updated Successfully");
            setVisible(false);
        } catch (Exception e) { e.printStackTrace(); }
    }
}