
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Transactions extends JFrame implements ActionListener {
    
    JButton deposit,withdrawal,fastcash,ministatement,balance,pinchange,exit;
    String pinno;

    Transactions(String pinno)
    {
        this.pinno=pinno;
        
        setLayout(null);
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image img2=img.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon img3=new ImageIcon(img2);
        JLabel image=new JLabel(img3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text=new JLabel("Please select your transction type");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
         deposit =new JButton("Deposit");
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
       image.add(deposit);
       
        withdrawal =new JButton("Cash Withdrawal");
        withdrawal.setBounds(355,415,150,30);
        withdrawal.addActionListener(this);
       image.add(withdrawal);
       
        fastcash =new JButton("FastCash");
        fastcash.setBounds(170,450,150,30);
        fastcash.addActionListener(this);
       image.add(fastcash);
       
        ministatement =new JButton("Mini Statement");
        ministatement.setBounds(355,450,150,30);
        ministatement.addActionListener(this);
       image.add(ministatement);
       
        pinchange  =new JButton("Pin change");
        pinchange.setBounds(170,485,150,30);
        pinchange.addActionListener(this);
       image.add(pinchange);
       
        balance  =new JButton("Balance Enquiry");
        balance.setBounds(355,485,150,30);
        balance.addActionListener(this);
       image.add(balance);
       
        exit  =new JButton("Exit");
        exit.setBounds(355,520,150,30);
        exit.addActionListener(this);
       image.add(exit);
       
       
       
       
       
       
       
        
    setSize(900,900);
    setLocation(300,0);
    setUndecorated(true);
    setVisible(true);
    
    
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==exit)
        {
        System.exit(0);
        }
        else if(ae.getSource()==deposit)
        {
          setVisible(false);
          new Deposit(pinno).setVisible(true);
        }
        else if(ae.getSource()==withdrawal)
        {
         setVisible(false);
         new Withdrawal(pinno).setVisible(true);
        }
        else if(ae.getSource()==fastcash)
        {
         setVisible(false);
         new Fastcash(pinno).setVisible(true);
        }
        else if(ae.getSource()==pinchange)
        {
         setVisible(false);
         new Pinchange(pinno).setVisible(true);
        }
        else if(ae.getSource()==balance)
        {
         setVisible(false);
         new Balanceenquiry(pinno).setVisible(true);
        }
        else if(ae.getSource()==ministatement)
        {
         
         new Ministatement(pinno).setVisible(true);
        }
    
    }
    public static void main(String args[]) {
       new Transactions("");
    }
}
        