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

public class ChangePassword extends JFrame implements ActionListener {
    JPasswordField tfold, tfnew; JButton update; String meter;
    ChangePassword(String meter) {
        this.meter = meter; setSize(400, 300); setLayout(new GridLayout(4, 2));
        ((JPanel)getContentPane()).setBorder(new javax.swing.border.EmptyBorder(50, 50, 50, 50));
        add(new JLabel("Old Pass")); tfold = new JPasswordField(); add(tfold);
        
        add(new JLabel("New Pass")); tfnew = new JPasswordField(); add(tfnew);
        add(new JLabel(""));
        add(new JLabel(""));

        update = new JButton("Update"); update.addActionListener(this); add(update);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            PreparedStatement ps = c.c.prepareStatement("UPDATE login SET password=? WHERE meter_no=? AND password=?");
            ps.setString(1, new String(tfnew.getPassword())); ps.setString(2, meter); ps.setString(3, new String(tfold.getPassword()));
            if(ps.executeUpdate() > 0) { JOptionPane.showMessageDialog(null, "Updated!"); setVisible(false); }
            else JOptionPane.showMessageDialog(null, "Wrong Old Password");
        } catch(Exception e) {}
    }
}