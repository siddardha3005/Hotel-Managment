/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class reception extends JFrame implements ActionListener {
   JButton jb1,jb2,jb3,jb4,jb5,jb6,jb7,jb8,jb9,jb10,jb11,jb12;
    reception()
    {
      setLayout(null);
     
      
         jb1=new JButton("New Customer Form");
        jb1.setBounds(30,30,200,30);
         jb1.setBackground(Color.BLACK);
       jb1.setForeground(Color.WHITE);
       jb1.addActionListener(this);
       add(jb1);
      
       
        jb2=new JButton("Rooms");
        jb2.setBounds(30,70,200,30);
         jb2.setBackground(Color.BLACK);
       jb2.setForeground(Color.WHITE);
        jb2.addActionListener(this);
       add(jb2);
        jb3=new JButton("Department");
        jb3.setBounds(30,110,200,30);
         jb3.setBackground(Color.BLACK);
       jb3.setForeground(Color.WHITE);
        jb3.addActionListener(this);
       add(jb3);
        jb4=new JButton("All Employees");
        jb4.setBounds(30,150,200,30);
         jb4.setBackground(Color.BLACK);
       jb4.setForeground(Color.WHITE);
         jb4.addActionListener(this);
       add(jb4);
         jb5=new JButton("Customer Info");
        jb5.setBounds(30,190,200,30);
         jb5.setBackground(Color.BLACK);
       jb5.setForeground(Color.WHITE);
         jb5.addActionListener(this);
       add(jb5);
         jb6=new JButton("Manager Info");
        jb6.setBounds(30,230,200,30);
         jb6.setBackground(Color.BLACK);
       jb6.setForeground(Color.WHITE);
         jb6.addActionListener(this);
       add(jb6);
       
         jb7=new JButton("CheckOut");
        jb7.setBounds(30,270,200,30);
         jb7.setBackground(Color.BLACK);
       jb7.setForeground(Color.WHITE);
         jb7.addActionListener(this);
       add(jb7);
        jb8=new JButton("Update Status");
        jb8.setBounds(30,310,200,30);
         jb8.setBackground(Color.BLACK);
       jb8.setForeground(Color.WHITE);
         jb8.addActionListener(this);
       add(jb8);
        jb9=new JButton("Update Room Status");
        jb9.setBounds(30,350,200,30);
         jb9.setBackground(Color.BLACK);
       jb9.setForeground(Color.WHITE);
         jb9.addActionListener(this);
       add(jb9);
         jb10=new JButton("Pickup Service");
        jb10.setBounds(30,390,200,30);
         jb10.setBackground(Color.BLACK);
       jb10.setForeground(Color.WHITE);
         jb10.addActionListener(this);
       add(jb10);
        jb11=new JButton("Search Room");
        jb11.setBounds(30,430,200,30);
         jb11.setBackground(Color.BLACK);
       jb11.setForeground(Color.WHITE);
         jb11.addActionListener(this);
       add(jb11);
        jb12=new JButton("Logout");
        jb12.setBounds(30,470,200,30);
         jb12.setBackground(Color.BLACK);
       jb12.setForeground(Color.WHITE);
         jb12.addActionListener(this);
       add(jb12);
      
      ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logo8.png"));
        Image i2=i1.getImage().getScaledInstance(350,350,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(280,80,350,350);
        add(label);
        
        
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      setSize(700,550);
      setLocation(300,250);
      setVisible(true);
        
        
        
        
        
        
        
        
        
        
        
}
    public void actionPerformed(ActionEvent ae)
    {
    
    if(ae.getSource()==jb1)
    {
    setVisible(false);
    new addcustomer();
    
  
            
    }else if(ae.getSource()==jb2)
    {
        setVisible(false);
        new room();
    
    }else if(ae.getSource()==jb3)
    {
        setVisible(false);
        new department();
    }
   else if(ae.getSource()==jb4)
    {
        setVisible(false);
        new employee();
    } else if(ae.getSource()==jb5)
    {
        setVisible(false);
        new customer();
    
    }else if(ae.getSource()==jb6)
    {
        setVisible(false);
        new manager();
    
    }else if(ae.getSource()==jb11)
    {
        setVisible(false);
        new searchroom();
    }else if(ae.getSource()==jb8)
    {
        setVisible(false);
        new updatecheck();
    }else if(ae.getSource()==jb9)
    {
        setVisible(false);
        new updateroom();
    }else if(ae.getSource()==jb10)
    {
        setVisible(false);
        new pickup();
    }else if(ae.getSource()==jb7)
    {
        setVisible(false);
        new checkout();
    }else if(ae.getSource()==jb12)
    {
        setVisible(false);
        System.exit(0);
    }
    
    }
    
    
    public static void main(String args[])    
    {
        new reception();
    }
}
