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
public class room extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    room()
    {
        setLayout(null);
      
            back=new JButton("Back");
       back.setBounds(400,400,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
        
        JLabel l1=new JLabel("Room Number");
        l1.setBounds(20,10,200,30);
        add(l1);
          
        JLabel l2=new JLabel("Availability");
        l2.setBounds(160,10,200,30);
        add(l2);
        
              JLabel l3=new JLabel("Cleaned Status");
        l3.setBounds(300,10,200,30);
        add(l3);
        
          
        JLabel l4=new JLabel("Price");
        l4.setBounds(440,10,200,30);
        add(l4);
        
          
        JLabel l5=new JLabel("Bed Type");
        l5.setBounds(580,10,200,30);
        add(l5);
    
        
        table =new JTable();
        table.setBounds(0,50,700,500);
        add(table);
        try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from room");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        
        
    
        
        
        
        
        
        
        
        
        
        setSize(700,500);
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
        new room();
    }
}
