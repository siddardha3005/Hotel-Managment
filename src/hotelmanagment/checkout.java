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
import java.util.Date;
public class checkout extends JFrame implements ActionListener{
    Choice cid;
    JTextField tfroom,tfintime,tfouttime;
    JButton check,back;
    checkout()
    {
        setLayout(null);
               getContentPane().setBackground(Color.WHITE);
        
        JLabel text=new JLabel("Checkout");
        text.setBounds(150,20,200,30);
        text.setFont(new Font("Raleway",Font.BOLD,20));
        text.setForeground(Color.RED);
        add(text);
        
         JLabel id=new JLabel("Customer ID:");
        id.setBounds(30,80,200,20);
        id.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(id);
        
        cid=new Choice();
        cid.setBounds(230,80,170,25);
        add(cid);
        
          ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/tick.png"));
        Image i2=i1.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(400,80,20,20);
        add(label);
        
         JLabel room=new JLabel("Room Number:");
         room.setBounds(30,140,200,20);
             room.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(room);
        
        tfroom=new JTextField();
        tfroom.setBounds(230,140,170,20);
        add(tfroom);
         JLabel intime=new JLabel("Checkin Time:");
         intime.setBounds(30,200,200,20);
             intime.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(intime);
        
        tfintime=new JTextField();
        tfintime.setBounds(230,200,170,20);
        add(tfintime);
        
         JLabel outtime=new JLabel("Checkout Time:");
         outtime.setBounds(30,260,200,20);
             outtime.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(outtime);
        Date date=new Date();
        
        tfouttime=new JTextField(""+date);
        tfouttime.setBounds(230,260,170,20);
        add(tfouttime);
        
        check=new JButton("Checkout");
     
  check.setBounds(60,320,100,30);
     
       check.setBackground(Color.BLACK);
     check.setForeground(Color.WHITE);
     check.addActionListener(this);
       add(check);
       
        back=new JButton("Back");
       back.setBounds(230,320,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
         try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from customer");
         while(rs.next())
         {
             cid.add(rs.getString("number"));
             tfroom.setText(rs.getString("room"));
             tfintime.setText(rs.getString("time"));
             
         }
        }catch(Exception e)
        {
            e.printStackTrace();
        }
         
        
        
        
        
        setBounds(300,200,600,400);
        setVisible(true);
        
        
        
        
    }
      public void actionPerformed(ActionEvent ae)
    {
    
    if(ae.getSource()==check)
    {
        String query1="delete from customer where number='"+cid.getSelectedItem()+"'";
        String query2="update room set availability='Available' where room_no='"+tfroom.getText()+"'";
    try
    {
        Conn c=new Conn();
        c.s.executeUpdate(query1);
        c.s.executeUpdate(query2);
        JOptionPane.showMessageDialog(null,"checkout done");
        setVisible(false);
        new reception();
    }catch(Exception e)
    {
        e.printStackTrace();
    }
    }else {
        setVisible(false);
        new reception();
        
    }
   
    
    
    
    
    
    
    
    
    }
    
    public static void main(String args[])
    {
        new checkout();
    }
}
