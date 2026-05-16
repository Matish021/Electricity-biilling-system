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

public class Project extends JFrame implements ActionListener {
    String userType, meter;

    Project(String userType, String meter) {
        this.userType = userType;
        this.meter = meter;
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
       
        //BACKGROUND IMAGE
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/elect1.png"));
        Image i2 = i1.getImage().getScaledInstance(1279, 620, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setBounds(0, 0, 1279, 620);
        add(background);
        
        //1. THE TITLE 
        JLabel titleLabel = new JLabel("<html>Welcome to the Ethiopia<br>Electric Utility Billing System</html>");
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
        titleLabel.setForeground(new Color(255, 165, 0)); 
        
        titleLabel.setBounds(650, 220, 600, 70); 
        background.add(titleLabel);

        //2. THE BODY 
        String bodyContent = "Pay your electricity bills with just a click and securely save your " +
                             "receipt for future reference. This system is designed to make " +
                             "billing fast, reliable, and convenient for all users. Manage your " +
                             "payments anytime and enjoy a smooth digital experience.";

        JTextArea bodyText = new JTextArea(bodyContent);
        
        bodyText.setBounds(670, 300, 350, 150); 
        
        bodyText.setFont(new Font("Tahoma", Font.PLAIN, 16));
        bodyText.setForeground(new Color(187, 245, 255));
        bodyText.setLineWrap(true);        
        bodyText.setWrapStyleWord(true);  
        bodyText.setOpaque(false);         
        bodyText.setEditable(false);
        bodyText.setFocusable(false);
        
        background.add(bodyText);

        JMenuBar mb = new JMenuBar();
        setJMenuBar(mb);

        // ADMIN ONLY MENU 
        if (userType.equals("Admin")) {
            JMenu master = new JMenu("Master");
            master.setForeground(new Color(0, 102, 102));
            
            
            JMenuItem nc = new JMenuItem("New Customer");
            nc.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon1.png"))); // Example Icon
            nc.addActionListener(this);
            
            JMenuItem cd = new JMenuItem("Customer Details");
            cd.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon2.png")));
            cd.addActionListener(this);
            
            JMenuItem dd = new JMenuItem("Deposit Details");
            dd.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon3.png")));
            dd.addActionListener(this);
            
            JMenuItem cb = new JMenuItem("Calculate Bill");
            cb.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon5.png")));
            cb.addActionListener(this);       
    
            master.add(nc); master.add(cd); master.add(dd); master.add(cb);
            mb.add(master);
        }
        
    

        // CUSTOMER ONLY MENU
        if (userType.equals("Customer")) {
            JMenu info = new JMenu("Information");
            info.setForeground(new Color(0, 102, 102));
            
            JMenuItem vi = new JMenuItem("View Information");
            vi.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon6.png")));
            vi.addActionListener(this);
            
            JMenuItem ui = new JMenuItem("Update Information");
            ui.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon4.png")));
            ui.addActionListener(this);
            
            info.add(vi); info.add(ui);
            mb.add(info);

            JMenu userMenu = new JMenu("User Services");
            userMenu.setForeground(new Color(0, 102, 102));
            
            JMenuItem pay = new JMenuItem("Pay Bill");
            pay.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon7.png")));
            pay.addActionListener(this);
            
            JMenuItem bd = new JMenuItem("Bill Details");
            bd.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon8.png")));
            bd.addActionListener(this);
            
            JMenuItem gb = new JMenuItem("Generate Bill");
            gb.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon9.png")));
            gb.addActionListener(this);
            
            userMenu.add(pay); userMenu.add(bd); userMenu.add(gb);
            mb.add(userMenu);
        }

        //  UTILITY MENU 
        JMenu util = new JMenu("Utility");
        util.setForeground(new Color(0, 102, 102));
        
        JMenuItem cp = new JMenuItem("Change Password");
        cp.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon10.png")));
        cp.addActionListener(this);
        
        JMenuItem lo = new JMenuItem("Logout");
        lo.setIcon(new ImageIcon(ClassLoader.getSystemResource("icon/icon11.png")));
        lo.addActionListener(this);
        
        util.add(cp); util.add(lo);
        mb.add(util);

        setLayout(new FlowLayout());
        setVisible(true);
    }
public void actionPerformed(ActionEvent ae) {
        String msg = ae.getActionCommand();
        if (msg.equals("Logout")) { setVisible(false); new Login(); }
        else if (msg.equals("New Customer")) new NewCustomer();
        else if (msg.equals("Customer Details")) new CustomerDetails();
        else if (msg.equals("Deposit Details")) new DepositDetails();
        else if (msg.equals("Calculate Bill")) new CalculateBill();
        else if (msg.equals("View Information")) new ViewInformation(meter);
        else if (msg.equals("Update Information")) new UpdateInformation(meter);
        else if (msg.equals("Pay Bill")) new PayBill(meter);
        else if (msg.equals("Bill Details")) new BillDetails(meter);
        else if (msg.equals("Generate Bill")) new GenerateBill(meter);
        else if (msg.equals("Change Password")) new ChangePassword(meter);
    }

    public static void main(String[] args) {
        new Project("Admin", "0000"); // For testing
    }
}