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
public class pickup extends JFrame implements ActionListener{
    JTable table;
    JButton back,submit;
    Choice cartype;
    JCheckBox aval;
    pickup()
    {
        setLayout(null);
       getContentPane().setBackground(Color.WHITE);
         back=new JButton("Back");
       back.setBounds(400,400,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
          submit=new JButton("Submit");
        submit.setBounds(200,400,100,30);
        submit.setBackground(Color.BLACK);
     submit.setForeground(Color.WHITE);
      submit.addActionListener(this);
       add( submit);
        
        
       JLabel text=new JLabel("Pick Up Service");
        text.setBounds(360,40,200,30);
         text.setFont(new Font("Raleway",Font.BOLD,20));
        add(text);
       
       JLabel car=new JLabel("Car Type:");
       car.setBounds(50,100,100,20);
       text.setFont(new Font("Raleway",Font.PLAIN,18));
       add(car);
       cartype=new Choice();
       cartype.setBounds(150,100,200,25);
       add(cartype);
       
         try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from driver");
         while(rs.next())
         {
             cartype.add(rs.getString("model"));
         }
        }catch(Exception e)
        {
            e.printStackTrace();
        }
       
  
       
    
        JLabel l1=new JLabel("Name");
        l1.setBounds(50,150,200,30);
        add(l1);
          
        JLabel l2=new JLabel("Age");
        l2.setBounds(200,150,200,30);
        add(l2);
        
              JLabel l3=new JLabel("Company");
        l3.setBounds(350,150,200,30);
        add(l3);
        
          
        JLabel l4=new JLabel("Model");
        l4.setBounds(500,150,200,30);
        add(l4);
        
          
        JLabel l5=new JLabel("Availability");
        l5.setBounds(650,150,200,30);
        add(l5);
       
        JLabel l6=new JLabel("Location");
        l6.setBounds(800,150,200,30);
        add(l6);
        
        table =new JTable();
        table.setBounds(10,200,900,500);
        add(table);
         
       
        try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from driver");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        
        
    
        
        
        
        
        
    
        
        
        
        
        
        
        
        
        
        setSize(900,500);
        setLocation(300,100);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource()==submit) 
        {
            try
            {
                String query1="select * from driver where model='"+cartype.getSelectedItem()+"'";
               
              Conn c=new Conn();
              ResultSet rs;
              
                  rs=c.s.executeQuery(query1);
              
               table.setModel(DbUtils.resultSetToTableModel(rs));
            }catch(Exception e)
            {
                e.printStackTrace();
            }
        } else
        {
                
        setVisible(false);
        new reception();
                }
        
        
        
    }
    public static void main(String args[])
    {
        new pickup();
    }
}
