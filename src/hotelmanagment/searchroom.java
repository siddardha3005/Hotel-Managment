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
public class searchroom extends JFrame implements ActionListener{
    JTable table;
    JButton back,submit;
    JComboBox bedtype;
    JCheckBox aval;
    searchroom()
    {
        setLayout(null);
       getContentPane().setBackground(Color.WHITE);
         back=new JButton("Back");
       back.setBounds(400,300,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
          submit=new JButton("Submit");
        submit.setBounds(200,300,100,30);
        submit.setBackground(Color.BLACK);
     submit.setForeground(Color.WHITE);
      submit.addActionListener(this);
       add( submit);
        
        
       JLabel text=new JLabel("Search for Room");
        text.setBounds(360,40,200,30);
         text.setFont(new Font("Raleway",Font.PLAIN,20));
        add(text);
       
       JLabel lblbed=new JLabel("Bed Type:");
       lblbed.setBounds(50,100,100,20);
       add(lblbed);
       
       bedtype=new JComboBox(new String[]{"single bed","Double Bed"});
bedtype.setBounds(150,100,150,25);
bedtype.setBackground(Color.WHITE);
add(bedtype);
       
       aval=new JCheckBox("Only Display Avaliable");
       aval.setBounds(550,100,150,25);
       aval.setBackground(Color.WHITE);
add(aval);
        JLabel l1=new JLabel("Room Number");
        l1.setBounds(50,150,200,30);
        add(l1);
          
        JLabel l2=new JLabel("Availability");
        l2.setBounds(250,150,200,30);
        add(l2);
        
              JLabel l3=new JLabel("Cleaned Status");
        l3.setBounds(430,150,200,30);
        add(l3);
        
          
        JLabel l4=new JLabel("Price");
        l4.setBounds(600,150,200,30);
        add(l4);
        
          
        JLabel l5=new JLabel("Bed Type");
        l5.setBounds(770,150,200,30);
        add(l5);
    
        
        table =new JTable();
        table.setBounds(10,200,900,400);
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
        
        
    
        
        
        
        
        
    
        
        
        
        
        
        
        
        
        
        setSize(900,400);
        setLocation(300,100);
        setVisible(true);
    }
     public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource()==submit) 
        {
            try
            {
                String query1="select * from room where bed_type='"+bedtype.getSelectedItem()+"'";
                String query2="select * from room where  availability='Available' AND bed_type='"+bedtype.getSelectedItem()+"'";
              Conn c=new Conn();
              ResultSet rs;
              if(aval.isSelected())
              {
                  rs=c.s.executeQuery(query2);
              }else
              {
                  rs=c.s.executeQuery(query1);
              }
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
        new searchroom();
    }
}
