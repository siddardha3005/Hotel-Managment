/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import net.proteanit.sql.*;
public class customer extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    customer()
    {
        setLayout(null);
      
            back=new JButton("Back");
       back.setBounds(600,200,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
        
        JLabel l1=new JLabel("Document Type");
        l1.setBounds(10,10,200,30);
        add(l1);
          
        JLabel l2=new JLabel("Number");
        l2.setBounds(250,10,200,30);
        add(l2);
        
              JLabel l3=new JLabel("Gender");
        l3.setBounds(400,10,200,30);
        add(l3);
        
          
        JLabel l4=new JLabel("Country");
        l4.setBounds(600,10,200,30);
        add(l4);
        
          
        JLabel l5=new JLabel("Time");
        l5.setBounds(800,10,200,30);
        add(l5);
      JLabel l6=new JLabel("Room");
        l6.setBounds(1000,10,200,30);
        add(l6);
    
        JLabel l7=new JLabel("Deposit");
        l7.setBounds(1200,10,200,30);
        add(l7);
        
        table =new JTable();
        table.setBounds(0,50,1300,300);
        add(table);
        try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from customer");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        
        
    
        
        
        
        
        
        
        
        
        
        setSize(1300,300);
        setLocation(200,120);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae)
    {
        setVisible(false);
        new reception();
        
        
        
        
    }
    public static void main(String args[])
    {
        new customer();
    }
}
