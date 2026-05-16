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
import java.sql.*;

public class ViewInformation extends JFrame {
    ViewInformation(String meter) {
        setSize(600, 400); setLayout(null); getContentPane().setBackground(Color.WHITE);
        JLabel name = new JLabel(""); name.setBounds(200, 50, 200, 20); add(name);
        JLabel met = new JLabel(meter); met.setBounds(200, 100, 200, 20); add(met);
        try {
            Conn c = new Conn();
            PreparedStatement ps = c.c.prepareStatement("select * from customer where meter_no = ?");
            ps.setString(1, meter);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) name.setText(rs.getString("name"));
        } catch(Exception e) {}
        add(new JLabel("Name:")).setBounds(50, 50, 100, 20);
        add(new JLabel("Meter:")).setBounds(50, 100, 100, 20);
        setVisible(true);
    }
}