
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    JButton login,signup,clear;
    JTextField cardTextFeild;
    JPasswordField pinTextFeild;
     
    Login()
{
    setTitle("ATM");
    setLayout(null);
    
    ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
    Image i2= i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
    ImageIcon i3=new ImageIcon(i2);
    JLabel label=new JLabel(i3);
    label.setBounds(70, 10, 100, 100);
    add(label);
    
    JLabel text=new JLabel("WELCOME TO ATM");
    text.setFont(new Font("osward", Font.BOLD, 40));
    text.setBounds(200, 40, 400, 40);
    add(text);
    
    getContentPane().setBackground(Color.WHITE);
    
    JLabel cardno=new JLabel("Card No");
    cardno.setFont(new Font("Raleway", Font.BOLD, 30));
    cardno.setBounds(120, 150, 150, 40);
    add(cardno);
    
     cardTextFeild=new JTextField();
    cardTextFeild.setBounds(300,150,230,30);
    cardTextFeild.setFont(new Font("Arial", Font.BOLD, 14));
    add(cardTextFeild);
   
    
    JLabel pin=new JLabel("Pin");
    pin.setFont(new Font("Raleway", Font.BOLD, 30));
    pin.setBounds(120, 220, 250, 30);
    add(pin);
    
     pinTextFeild=new JPasswordField();
    pinTextFeild.setBounds(300,220,230,30);
    pinTextFeild.setFont(new Font("Arial", Font.BOLD, 14));

    add(pinTextFeild);
    
     login= new JButton("SIGN IN");
    login.setBounds(300,300,100,30);
    login.setBackground(Color.BLACK);
    login.setForeground(Color.WHITE);
    login.addActionListener(this);
    add(login);
    
     clear= new JButton("CLEAR");
    clear.setBounds(430,300,100,30);
    clear.setBackground(Color.BLACK);
    clear.setForeground(Color.WHITE);
    clear.addActionListener(this);
    add(clear);
    
     signup= new JButton("SIGN UP");
    signup.setBounds(300,350,230,30);
    signup.setBackground(Color.BLACK);
    signup.setForeground(Color.WHITE);
    signup.addActionListener(this);
    add(signup);
    
    setSize(800, 480);
    setVisible(true);
    setLocation(350, 200);
    
}

public void actionPerformed(ActionEvent ae)
{
    try{
    if(ae.getSource()== clear)
    {
         cardTextFeild.setText("");
         pinTextFeild.setText("");
    }
    else if(ae.getSource()==login)
    {
        Conn conn=new Conn();
        String cardno=cardTextFeild.getText();
        String pinno=pinTextFeild.getText();
        String query="select * from login where cardnumber= '"+cardno+"' and pinnumber= '"+pinno+"'";
        
   
         ResultSet rs=conn.s.executeQuery(query);
         if(rs.next())
         {
          setVisible(false);
          new Transactions(pinno).setVisible(true);
         }
         else
         {
         JOptionPane.showMessageDialog(null,"Incorrect Card no and pin");
         }
        }
       else if(ae.getSource()==signup)
        {
                  setVisible(false);
                  new SignUp1().setVisible(true);
          }
        } 

        catch(Exception e){
        System.out.println(e);
        }
    }
    
    

    
    public static void main(String args[]) {
        new Login().setVisible(true);
    }
}
