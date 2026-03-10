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
        
public class updateroom extends JFrame implements ActionListener {
    Choice cid;
    JTextField tfroom,tfaval,tfstatus;
    JButton check,update,back;
    updateroom()
    {
        setLayout(null);
        
        
           getContentPane().setBackground(Color.WHITE);
        JLabel text=new JLabel("Update Room Status");
        text.setBounds(120,20,200,30);
        text.setFont(new Font("Raleway",Font.BOLD,20));
        text.setForeground(Color.RED);
        add(text);
        
        JLabel id=new JLabel("Customer ID:");
        id.setBounds(30,80,200,20);
        id.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(id);
        
        cid=new Choice();
        cid.setBounds(230,80,150,25);
        add(cid);
         try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from customer");
         while(rs.next())
         {
             cid.add(rs.getString("number"));
         }
        }catch(Exception e)
        {
            e.printStackTrace();
        }
         
         
         JLabel room=new JLabel("Room Number:");
         room.setBounds(30,140,200,20);
             room.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(room);
        
        tfroom=new JTextField();
        tfroom.setBounds(230,140,150,20);
        add(tfroom);
        
         JLabel aval=new JLabel("Availablity:");
         aval.setBounds(30,190,200,20);
             aval.setFont(new Font("Raleway",Font.PLAIN,18));
             add(aval);
             
               tfaval=new JTextField();
        tfaval.setBounds(230,190,150,20);
        add(tfaval);
              JLabel status=new JLabel("Cleaning Status:");
      status.setBounds(30,240,200,20);
          status.setFont(new Font("Raleway",Font.PLAIN,18));
             add(status);
               tfstatus=new JTextField();
        tfstatus.setBounds(230,240,150,20);
        add(tfstatus);
              
        
            check=new JButton("Check");
     
  check.setBounds(60,300,100,30);
     
       check.setBackground(Color.BLACK);
     check.setForeground(Color.WHITE);
      check.addActionListener(this);
       add(check);
        
             update=new JButton("Update");
     
   update.setBounds(200,300,100,30);
     
       update.setBackground(Color.BLACK);
     update.setForeground(Color.WHITE);
    update.addActionListener(this);
       add( update);
       
    
            back=new JButton("Back");
       back.setBounds(150,350,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logo7.png"));
        Image i2=i1.getImage().getScaledInstance(400,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(500,40,400,250);
        add(label);
        
        
        
        
       setBounds(300,200,980,450);
        setVisible(true);
        
        
}
     public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource()==check)
                {
                    String id=cid.getSelectedItem();
                    String query="select * from customer where number='"+id+"'";
                    try
                    {
                        Conn c=new Conn();
                        ResultSet rs=c.s.executeQuery(query);
                        while(rs.next())
                        {
                            tfroom.setText(rs.getString("room"));
                           
                        }
                    
                        ResultSet rs2=c.s.executeQuery("select * from room where room_no='"+tfroom.getText()+"'");
                        while(rs2.next())
                        {
                            tfaval.setText(rs2.getString("availability"));
                            tfstatus.setText(rs2.getString("clean_status"));
                        }
                        
                        
                        
                        
                        
                }catch(Exception e)
                {
                    e.printStackTrace();
                }
                
                }else if(ae.getSource()==update)
                {
                    String number=cid.getSelectedItem();
                    String room=tfroom.getText();
                         String available=tfaval.getText();
                              String status=tfstatus.getText();
                       
                       try
                       {
                           Conn c=new Conn();
                          c.s.executeUpdate("update room set availability='"+available+"',clean_status='"+status+"' where room_no='"+room+"'");
                           JOptionPane.showMessageDialog(null,"Data updated sucesfully");
                           setVisible(false);
                           new reception();
                       }catch(Exception e)
                {
                    e.printStackTrace();
                }
                        
                }else 
                {
                    setVisible(false);
                    new reception();
                    
                        }
                }
    
    
    
    
    
    
    
    
     
    
    
    
    public static void main(String argsp[])
    {
        new updateroom();
    }}
