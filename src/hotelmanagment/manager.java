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
public class manager extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    manager()
    {
        setLayout(null);
      
            back=new JButton("Back");
       back.setBounds(400,400,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
        
        JLabel l1=new JLabel("Name");
        l1.setBounds(20,10,200,30);
        add(l1);
          
        JLabel l2=new JLabel("Age");
        l2.setBounds(160,10,200,30);
        add(l2);
        
              JLabel l3=new JLabel("Gender");
        l3.setBounds(250,10,200,30);
        add(l3);
        
          
        JLabel l4=new JLabel("Job");
        l4.setBounds(350,10,200,30);
        add(l4);
        
          
        JLabel l5=new JLabel("Email");
        l5.setBounds(500,10,200,30);
        add(l5);
    JLabel l6=new JLabel("Aadhar");
        l6.setBounds(620,10,200,30);
        add(l6);
    
        JLabel l7=new JLabel("Phone");
        l7.setBounds(700,10,200,30);
        add(l7);
    
        JLabel l8=new JLabel("Salary");
        l8.setBounds(820,10,200,30);
        add(l8);
    
        
        table =new JTable();
        table.setBounds(0,50,900,700);
        add(table);
        try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from emplo where job='Manager'");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        
        
    
        
        
        
        
        
        
        
        
        
        setSize(900,700);
        setLocation(300,100);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae)
    {
        setVisible(false);
        new reception();
        
        
        
        
    }
    public static void main(String args[])
    {
        new manager();
    }
}
