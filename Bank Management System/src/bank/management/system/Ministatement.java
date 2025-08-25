
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.sql.*;



public class Ministatement extends JFrame {
    String pinno;
    Ministatement(String pinno)
    {
          setLayout(null);
        setTitle("Mini statement");
       
        
        JLabel mini=new JLabel();
        mini.setBounds(20,140,400,200);
        add(mini);
        
        JLabel bankname=new JLabel("BANK OF INDIA");
        bankname.setBounds(150,20,100,20);
        add(bankname);
        
        JLabel card=new JLabel();
        card.setBounds(20,80,300,20);
        add(card);
        
        JLabel balance=new JLabel();
        balance.setBounds(20,400,300,20);
        add(balance);
        
        
        
        try {
    Conn conn = new Conn();
    ResultSet rs = conn.s.executeQuery("select * from login where pinnumber = '"+pinno+"'");
    while(rs.next()) {
        card.setText("CARD NUMBER - " 
            + rs.getString("cardnumber").substring(0,4) 
            + "XXXXXXXX" 
            + rs.getString("cardnumber").substring(12));
    }
} catch(Exception e) {
    e.printStackTrace();
}

try {
    Conn c = new Conn();
    int bal = 0;
    ResultSet rs = c.s.executeQuery("select * from bank where pinno = '"+pinno+"'");
    
    StringBuilder sb = new StringBuilder("<html>");
    while(rs.next()) {
        sb.append(rs.getString("date"))
          .append("&nbsp;&nbsp;&nbsp;&nbsp;")
          .append(rs.getString("type"))
          .append("&nbsp;&nbsp;&nbsp;&nbsp;")
          .append(rs.getString("amount"))
          .append("<br>");
        
        if(rs.getString("type").equals("Deposit")) {
            bal += Integer.parseInt(rs.getString("amount"));
        } else {
            bal -= Integer.parseInt(rs.getString("amount"));
        }
    }
    sb.append("</html>");
    mini.setText(sb.toString());
    balance.setText("Your current account balance is Rs. " + bal);
} catch(Exception e) {
    e.printStackTrace();
}

       
        setSize(400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        
        
    }

    
    public static void main(String args[]) {
        new Ministatement("");
    }
}
