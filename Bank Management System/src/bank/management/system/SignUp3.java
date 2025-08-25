package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignUp3 extends JFrame implements ActionListener {
    
    JRadioButton current, saving, fixed, recurring;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;   // ✅ added

    SignUp3(String formno) {
        this.formno = formno;   // ✅ assign formno
        setLayout(null);
        
        JLabel l1 = new JLabel("Page 3: ACCOUNT DETAILS");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 40, 400, 40);
        add(l1);
        
        JLabel accountType = new JLabel("Account Type:");
        accountType.setFont(new Font("Raleway", Font.BOLD, 22));
        accountType.setBounds(100, 140, 200, 30);
        add(accountType);
        
        current = new JRadioButton("Current Account");
        current.setFont(new Font("Raleway", Font.BOLD, 16));
        current.setBackground(Color.WHITE);
        current.setBounds(100, 180, 250, 20);
        add(current);
        
        saving = new JRadioButton("Saving Account");
        saving.setFont(new Font("Raleway", Font.BOLD, 16));
        saving.setBackground(Color.WHITE);
        saving.setBounds(350, 180, 250, 20);
        add(saving);
        
        fixed = new JRadioButton("Fixed Account");
        fixed.setFont(new Font("Raleway", Font.BOLD, 16));
        fixed.setBackground(Color.WHITE);
        fixed.setBounds(100, 220, 250, 20);
        add(fixed);
        
        recurring = new JRadioButton("Recurring Account");
        recurring.setFont(new Font("Raleway", Font.BOLD, 16));
        recurring.setBackground(Color.WHITE);
        recurring.setBounds(350, 220, 270, 20);
        add(recurring);
        
        ButtonGroup groupacc = new ButtonGroup();
        groupacc.add(current);
        groupacc.add(saving);
        groupacc.add(recurring);
        groupacc.add(fixed);
        
        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 22));
        cardno.setBounds(100, 300, 200, 30);
        add(cardno);
        
        JLabel no = new JLabel("XXXX-XXXX-XXXX-4141");
        no.setFont(new Font("Raleway", Font.BOLD, 22));
        no.setBounds(330, 300, 300, 30);
        add(no);
        
        JLabel cardinfo = new JLabel("This is your 16 digit cardno");
        cardinfo.setFont(new Font("Raleway", Font.BOLD, 12));
        cardinfo.setBounds(100, 330, 300, 20);
        add(cardinfo);
        
        JLabel pin = new JLabel("Pin no:");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100, 370, 200, 30);
        add(pin);
        
        JLabel pinno = new JLabel("XXXX");
        pinno.setFont(new Font("Raleway", Font.BOLD, 22));
        pinno.setBounds(330, 370, 300, 30);
        add(pinno);
        
        JLabel pininfo = new JLabel("This is your 4 digit Pin no");
        pininfo.setFont(new Font("Raleway", Font.BOLD, 12));
        pininfo.setBounds(100, 400, 300, 20);
        add(pininfo);
        
        JLabel services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway", Font.BOLD, 18));
        services.setBounds(100, 450, 300, 22);
        add(services);
        
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBounds(100, 470, 200, 30);
        add(c1);
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBounds(350, 470, 200, 30);
        add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBounds(100, 500, 200, 30);
        add(c3);
        
        c4 = new JCheckBox("Email & Sms alert");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBounds(350, 500, 200, 30);
        add(c4);
        
        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBounds(100, 530, 200, 30);
        add(c5);
        
        c6 = new JCheckBox("E statement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBounds(350, 530, 200, 30);
        add(c6);
        
        c7 = new JCheckBox("I hereby declare that the above entered details are correct!");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBounds(100, 550, 600, 30);
        add(c7);
        
        submit = new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBounds(250, 570, 100, 30);
        submit.addActionListener(this);
        add(submit);
        
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBounds(420, 570, 100, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850, 900);
        setLocation(350, 0);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String accountType = null;
            if (saving.isSelected()) accountType = "Saving Account";
            else if (current.isSelected()) accountType = "Current Account";
            else if (recurring.isSelected()) accountType = "Recurring Account";
            else if (fixed.isSelected()) accountType = "Fixed Account";
            
            Random random = new Random();
            String cardNumber = "" + Math.abs((random.nextLong() % 90000000L) + 5040936000000000L);
            String pinNumber = "" + Math.abs((random.nextLong() % 9000L) + 1000L);
            
            String facility = "";
            if (c1.isSelected())
                facility += " ATM CARD";
            if (c2.isSelected())
                facility += " Internet Banking";
            if (c3.isSelected())
                facility += " Mobile Banking";
            if (c4.isSelected())
                facility += " Email & SMS Alert";
            if (c5.isSelected()) 
                facility += " Cheque Book";
            if (c6.isSelected())
                
                facility += " E-Statement";
            
            try {
                if (accountType == null) {
                    JOptionPane.showMessageDialog(null, "Account type is required");
                } else {
                    Conn conn = new Conn();
                    String query1 = "insert into SignUp3 values('" + formno + "','" + accountType + "' ,'" + cardNumber + "','" + pinNumber + "','" + facility + "')";
                    String query2="insert into login values('"+formno+"','"+cardNumber+"','"+pinNumber+"')";
                    conn.s.executeUpdate(query1);
                    conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null, "Account Created Successfully\nCard No: " + cardNumber + "\nPIN: " + pinNumber);
                }
                setVisible(false);
                new Deposit(pinNumber).setVisible(false);
            } catch (Exception e) {
                System.out.println(e);
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    
    public static void main(String args[]) {
        new SignUp2("").setVisible(true);  // ✅ test with dummy form number
    }
}
