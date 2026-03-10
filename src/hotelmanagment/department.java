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
public class department extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    department()
    {
        setLayout(null);
      
            back=new JButton("Back");
       back.setBounds(200,200,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
        
        JLabel l1=new JLabel("Department");
        l1.setBounds(100,10,200,30);
        add(l1);
          
        JLabel l2=new JLabel("Budget");
        l2.setBounds(300,10,200,30);
        add(l2);
        
             
    
        
        table =new JTable();
        table.setBounds(0,50,500,300);
        add(table);
        try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from department");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        
        
    
        
        
        
        
        
        
        
        
        
        setSize(500,300);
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
        new department();
    }
}
