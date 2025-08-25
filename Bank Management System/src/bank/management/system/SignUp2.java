package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SignUp2 extends JFrame implements ActionListener {
    
    JTextField panTextFeild, adharTextFeild;
    JButton next;
    JRadioButton syes, sno, eyes, eno; 
    JComboBox religion, category, income, educational, occupation;
    String formno;
    
    SignUp2(String formno) {
        this.formno = formno;
        
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION - FORM PAGE 2");
        
        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);
        
        JLabel name = new JLabel("Religion:" );
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        name.setBounds(100, 140, 200, 30);
        add(name);
        
        String valReligion[] = {"Hindu","Muslim","Sikh","Christian","Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        JLabel fname = new JLabel("Category:" );
        fname.setFont(new Font("Raleway", Font.BOLD, 22));
        fname.setBounds(100, 190, 200, 30);
        add(fname);
        
        String valCategory[] = {"General","OBC","NT","Koli","Other"};
        category = new JComboBox(valCategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);
        
        JLabel dob = new JLabel("Income:" );
        dob.setFont(new Font("Raleway", Font.BOLD, 22));
        dob.setBounds(100, 240, 200, 30);
        add(dob);
        
        String valIncome[] = {"null","<1,50,000","<2,50,000","<5,00,000","Up to 10,00,000"};
        income = new JComboBox(valIncome);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);
        
        JLabel gender = new JLabel("Educational:" );
        gender.setFont(new Font("Raleway", Font.BOLD, 22));
        gender.setBounds(100, 290, 200, 30);
        add(gender);
        
        String eduValues[] = {"Non-Graduate","Graduate","12th Pass","10th Pass","Post-Graduation"};
        educational = new JComboBox(eduValues);
        educational.setBounds(300, 290, 400, 30);
        educational.setBackground(Color.WHITE);
        add(educational); 

        JLabel marital = new JLabel("Occupation:" );
        marital.setFont(new Font("Raleway", Font.BOLD, 22));
        marital.setBounds(100, 340, 200, 30);
        add(marital);
        
        String valOccupation[] = {"Business","Student","Retired","Salaried","Self-Employed"};
        occupation = new JComboBox(valOccupation);   
        occupation.setBounds(300, 340, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        JLabel panno = new JLabel("Pan Number:" );
        panno.setFont(new Font("Raleway", Font.BOLD, 22));
        panno.setBounds(100, 390, 200, 30);
        add(panno);
        
        panTextFeild = new JTextField();
        panTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
        panTextFeild.setBounds(300, 390, 400, 30);
        add(panTextFeild);
        
        JLabel adhar = new JLabel("Adhar Number:" );
        adhar.setFont(new Font("Raleway", Font.BOLD, 22));
        adhar.setBounds(100, 440, 200, 30);
        add(adhar);
        
        adharTextFeild = new JTextField();
        adharTextFeild.setFont(new Font("Raleway", Font.BOLD, 14));
        adharTextFeild.setBounds(300, 440, 400, 30);
        add(adharTextFeild);
        
        JLabel existingacc = new JLabel("Existing Account:" );
        existingacc.setFont(new Font("Raleway", Font.BOLD, 22));
        existingacc.setBounds(100, 490, 200, 30);
        add(existingacc);
        
        eyes = new JRadioButton("Yes");
        eyes.setFont(new Font("Raleway", Font.BOLD, 14));
        eyes.setBounds(300, 490, 100, 30);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setFont(new Font("Raleway", Font.BOLD, 14));
        eno.setBounds(450, 490, 100, 30);
        add(eno);
        
        ButtonGroup existing = new ButtonGroup();
        existing.add(eyes);
        existing.add(eno);
        
        JLabel seniorcitizen = new JLabel("Senior Citizen:" );
        seniorcitizen.setFont(new Font("Raleway", Font.BOLD, 22));
        seniorcitizen.setBounds(100, 540, 200, 30);
        add(seniorcitizen);
        
        syes = new JRadioButton("Yes");
        syes.setFont(new Font("Raleway", Font.BOLD, 14));
        syes.setBounds(300, 540, 100, 30);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setFont(new Font("Raleway", Font.BOLD, 14));
        sno.setBounds(450, 540, 100, 30);
        add(sno);
        
        ButtonGroup citizen = new ButtonGroup();
        citizen.add(syes);
        citizen.add(sno);
        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.white);
        
        setSize(850, 800);
        setVisible(true);
        setLocation(350, 10);
    }

    public void actionPerformed(ActionEvent ae) {
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducational = (String) educational.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem(); 
        
        String seniorcitizen = null;
        if (syes.isSelected()) {
            seniorcitizen = "Yes";
        } else if (sno.isSelected()) {
            seniorcitizen = "No";
        }
        
        String existingacc = null;
        if (eyes.isSelected()) {
            existingacc = "Yes";
        } else if (eno.isSelected()) {
            existingacc = "No";
        }
        
        String pan = panTextFeild.getText();
        String adhar = adharTextFeild.getText();
        
        try {
            Conn c = new Conn();
            
            // ✅ Correct table name and columns
            String query = "insert into signuptwo (formno, religion, category, income, educational, occupation, existingacc, seniorcitizen, pan, adhar) "
                         + "values('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+sincome+"', '"+seducational+"', '"+soccupation+"', '"+existingacc+"', '"+seniorcitizen+"', '"+pan+"', '"+adhar+"')";
            
            c.s.executeUpdate(query);
            
            // move to next page
            new SignUp3(formno).setVisible(true);
            setVisible(false);
            
        } catch (Exception e) {
            e.printStackTrace();   // show in console
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage()); // show popup
        }
    }
    
    public static void main(String args[]) {
        new SignUp2("").setVisible(true);
    }
}
