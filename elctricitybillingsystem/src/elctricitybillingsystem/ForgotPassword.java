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

public class ForgotPassword extends JFrame implements ActionListener {
    JTextField tfmeter, tfname; JPasswordField tfnew; JButton reset;
    ForgotPassword() {
        setSize(500, 400); setLayout(null);
        JLabel l1 = new JLabel("Meter"); l1.setBounds(50,50,100,20); add(l1);
        tfmeter = new JTextField(); tfmeter.setBounds(200,50,150,20); add(tfmeter);
        JLabel l2 = new JLabel("Name"); l2.setBounds(50,100,100,20); add(l2);
        tfname = new JTextField(); tfname.setBounds(200,100,150,20); add(tfname);
        JLabel l3 = new JLabel("New Pass"); l3.setBounds(50,150,100,20); add(l3);
        tfnew = new JPasswordField(); tfnew.setBounds(200,150,150,20); add(tfnew);
        reset = new JButton("Reset"); reset.setBounds(150,220,100,25); reset.addActionListener(this); add(reset);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            PreparedStatement ps = c.c.prepareStatement("UPDATE login SET password=? WHERE meter_no=? AND name=?");
            ps.setString(1, new String(tfnew.getPassword())); ps.setString(2, tfmeter.getText()); ps.setString(3, tfname.getText());
            if(ps.executeUpdate() > 0) { JOptionPane.showMessageDialog(null, "Success!"); setVisible(false); new Login(); }
            else JOptionPane.showMessageDialog(null, "User Not Found");
        } catch(Exception e) {}
    }
}