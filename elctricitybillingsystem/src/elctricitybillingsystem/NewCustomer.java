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

public class NewCustomer extends JFrame implements ActionListener {
    JTextField tfname, tfaddress, tfmeter, tfpass;
    JButton next, cancel;

    public NewCustomer() {
        super("Register New Customer");
        setSize(700, 500);
        setLocation(400, 200);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        
        JLabel lblname = new JLabel("Customer Name");
        lblname.setBounds(50, 50, 150, 20);
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(200, 50, 150, 20);
        add(tfname);

        JLabel lblmet = new JLabel("Meter Number");
        lblmet.setBounds(50, 100, 150, 20);
        add(lblmet);
        
        tfmeter = new JTextField();
        tfmeter.setBounds(200, 100, 150, 20);
        add(tfmeter);

        JLabel lbladdr = new JLabel("Address");
        lbladdr.setBounds(50, 150, 150, 20);
        add(lbladdr);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200, 150, 150, 20);
        add(tfaddress);

        JLabel lblp = new JLabel("Set Password");
        lblp.setBounds(50, 200, 150, 20);
        add(lblp);
        
        tfpass = new JTextField();
        tfpass.setBounds(200, 200, 150, 20);
        add(tfpass);

       
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/hicon1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(380, 200, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(350, 100, 380, 200); // Placed on the right side
        add(image);

        
        
        // Next/Submit Button with save.png icon
        next = new JButton("Submit");
        next.setBounds(80, 300, 120, 30);
        next.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/Save.png"))); // 16x16 icon
        next.addActionListener(this);
        add(next);

        // Cancel Button with cancel.png icon
        cancel = new JButton("Cancel");
        cancel.setBounds(230, 300, 120, 30);
        cancel.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/Cancel.png")));
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            String name = tfname.getText();
            String meter = tfmeter.getText();
            String address = tfaddress.getText();
            String password = tfpass.getText();

            try {
                Conn c = new Conn();
                // Securely insert into customer table
                String query1 = "INSERT INTO customer VALUES (?, ?, ?, 'Residential', 'Cash')";
                PreparedStatement ps1 = c.c.prepareStatement(query1);
                ps1.setString(1, name);
                ps1.setString(2, meter);
                ps1.setString(3, address);
                ps1.executeUpdate();

                // Securely insert into login table
                String query2 = "INSERT INTO login VALUES (?, '', ?, ?, 'Customer')";
                PreparedStatement ps2 = c.c.prepareStatement(query2);
                ps2.setString(1, meter);
                ps2.setString(2, name);
                ps2.setString(3, password);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(null, "Customer Details Added Successfully");
                setVisible(false);
                
                // Navigate to next technical detail screen
                new MeterInfo(meter);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }
public static void main(String[] args) {
        new NewCustomer();
    }
}