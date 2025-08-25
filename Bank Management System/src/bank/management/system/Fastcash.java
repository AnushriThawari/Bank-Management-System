
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;


public class Fastcash extends JFrame implements ActionListener {
    
    JButton deposit,withdrawal,fastcash,ministatement,balance,pinchange,back;
    String pinno;

    Fastcash(String pinno)
    {
        this.pinno=pinno;
        
        setLayout(null);
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image img2=img.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon img3=new ImageIcon(img2);
        JLabel image=new JLabel(img3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text=new JLabel("Please select your withdrawal amount ");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
         deposit =new JButton("Rs.100");
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
       image.add(deposit);
       
        withdrawal =new JButton("Rs.500");
        withdrawal.setBounds(355,415,150,30);
        withdrawal.addActionListener(this);
       image.add(withdrawal);
       
        fastcash =new JButton("Rs.1000");
        fastcash.setBounds(170,450,150,30);
        fastcash.addActionListener(this);
       image.add(fastcash);
       
        ministatement =new JButton("Rs.2000");
        ministatement.setBounds(355,450,150,30);
        ministatement.addActionListener(this);
       image.add(ministatement);
       
        pinchange  =new JButton("Rs.5000");
        pinchange.setBounds(170,485,150,30);
        pinchange.addActionListener(this);
       image.add(pinchange);
       
        balance  =new JButton("Rs.10000");
        balance.setBounds(355,485,150,30);
        balance.addActionListener(this);
       image.add(balance);
       
        back  =new JButton("back");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
       image.add(back);
       
       
       
       
       
       
       
        
    setSize(900,900);
    setLocation(300,0);
    setUndecorated(true);
    setVisible(true);
    
    
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==back)
        {
        setVisible(false);
        new Transactions(pinno).setVisible(true);
        }
        else 
        {
        
        String amount=((JButton)ae.getSource()).getText().substring(3);
        Conn con=new Conn();
        try{
            ResultSet rs=con.s.executeQuery("select * from bank where pinno = '"+pinno+"'");
            
            
        int balance= 0;
        while(rs.next())
        {
         if(rs.getString("type").equals("Deposit"))
         {
          balance +=Integer.parseInt(rs.getString("amount"));
         }
         else
         {
          balance-=Integer.parseInt(rs.getString("amount"));
         }
        }
        
        if(ae.getSource()!=back && balance<Integer.parseInt(amount))
        {
               JOptionPane.showMessageDialog(null,"Insufficient Balance!");
               return;
        }
        else
        {
          Date date=new Date();
          
          String query="insert into bank values('"+pinno +"','"+date +"','withdrawal ','"+amount +"')";
          con.s.executeUpdate(query);
          JOptionPane.showMessageDialog(null,"Rs." + amount +"Debited successfully!");
          
          setVisible(false);
          new Transactions(pinno).setVisible(true);
        }
        }catch(Exception e)
        {
         System.out.println(e);
        }
        
                }
    
    }
    public static void main(String args[]) {
       new Fastcash("");
    }
}
        