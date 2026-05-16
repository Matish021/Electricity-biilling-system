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

public class Login extends JFrame implements ActionListener {
    JTextField tfuser; JPasswordField tfpass; Choice logAs; 
    JButton login, forgot, cancel;

    Login() {
        super("EEU Login Page");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        //SIDE IMAGE
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        JLabel imageLabel = new JLabel(new ImageIcon(i2));
        imageLabel.setBounds(0, 0, 250, 250);
        add(imageLabel);

        
        JLabel lbluser = new JLabel("Username/Meter"); lbluser.setBounds(300, 30, 150, 20); add(lbluser);
        tfuser = new JTextField(); tfuser.setBounds(450, 30, 150, 20); add(tfuser);

        JLabel lblpass = new JLabel("Password"); lblpass.setBounds(300, 70, 100, 20); add(lblpass);
        tfpass = new JPasswordField(); tfpass.setBounds(450, 70, 150, 20); add(tfpass);

        JLabel lbllog = new JLabel("Log in as"); lbllog.setBounds(300, 110, 100, 20); add(lbllog);
        logAs = new Choice(); logAs.add("Admin"); logAs.add("Customer");
        logAs.setBounds(450, 110, 150, 20); add(logAs);

        
        
        // 1. Login Button
        login = new JButton("Login");
        login.setBounds(300, 170, 120, 25);
        login.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/Login.png"))); 
        login.addActionListener(this);
        add(login);

        // 2. Cancel Button
        cancel = new JButton("Cancel");
        cancel.setBounds(430, 170, 120, 25);
        cancel.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/Cancel.png"))); 
        cancel.addActionListener(this);
        add(cancel);

        // 3. Forgot Button 
        forgot = new JButton("Forgot Password");
        forgot.setBounds(330, 210, 200, 25);
        forgot.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/forgot.png"))); 
        forgot.addActionListener(this);
        add(forgot);

        setSize(640, 300); setLocation(400, 200); setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            try {
                Conn c = new Conn();
                String query = "select * from login where " + (logAs.getSelectedItem().equals("Admin") ? "username" : "meter_no") + " = ? and password = ? and user_type = ?";
                PreparedStatement pstmt = c.c.prepareStatement(query);
                pstmt.setString(1, tfuser.getText());
                pstmt.setString(2, new String(tfpass.getPassword()));
                pstmt.setString(3, logAs.getSelectedItem());
                ResultSet rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    setVisible(false);
                    new Project(logAs.getSelectedItem(), rs.getString("meter_no"));
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Credentials");
                }
            } catch (Exception e) { e.printStackTrace(); }
        } 
        else if (ae.getSource() == cancel) {
            System.exit(0);
        } 
        else if (ae.getSource() == forgot) {
            setVisible(false);
            new ForgotPassword();
        }
    }

    public static void main(String[] args) { 
        new Login(); 
    }
}