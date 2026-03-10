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
        
public class updatecheck extends JFrame implements ActionListener {
    Choice cid;
    JTextField tfroom,tftime,tfpaid,tfpending;
    JButton check,update,back;
    updatecheck()
    {
        setLayout(null);
        
        
           getContentPane().setBackground(Color.WHITE);
        JLabel text=new JLabel("Update Status");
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
         room.setBounds(30,130,200,20);
             room.setFont(new Font("Raleway",Font.PLAIN,18));
        
        add(room);
        
        tfroom=new JTextField();
        tfroom.setBounds(230,130,150,20);
        add(tfroom);
        
         JLabel time=new JLabel("Checkin Time:");
         time.setBounds(30,180,200,20);
             time.setFont(new Font("Raleway",Font.PLAIN,18));
             add(time);
             
               tftime=new JTextField();
        tftime.setBounds(230,180,170,20);
        add(tftime);
              JLabel paid=new JLabel("Amount Paid:");
      paid.setBounds(30,230,200,20);
          paid.setFont(new Font("Raleway",Font.PLAIN,18));
             add(paid);
               tfpaid=new JTextField();
        tfpaid.setBounds(230,230,150,20);
        add(tfpaid);
              JLabel pending=new JLabel("Pending Amount:");
   pending.setBounds(30,280,200,20);
            pending.setFont(new Font("Raleway",Font.PLAIN,18));
         add(pending);
          tfpending=new JTextField();
        tfpending.setBounds(230,280,150,20);
        add(tfpending);
        
            check=new JButton("Check");
     
  check.setBounds(60,350,100,30);
     
       check.setBackground(Color.BLACK);
     check.setForeground(Color.WHITE);
      check.addActionListener(this);
       add(check);
        
             update=new JButton("Update");
     
   update.setBounds(200,350,100,30);
     
       update.setBackground(Color.BLACK);
     update.setForeground(Color.WHITE);
    update.addActionListener(this);
       add( update);
       
    
            back=new JButton("Back");
       back.setBounds(150,400,100,30);
       back.setBackground(Color.BLACK);
     back.setForeground(Color.WHITE);
     back.addActionListener(this);
       add(back);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/check.png"));
        Image i2=i1.getImage().getScaledInstance(350,350,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(500,40,350,350);
        add(label);
        
        
        
        
       setBounds(300,200,980,500);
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
                             tftime.setText(rs.getString("time"));
                              tfpaid.setText(rs.getString("deposit"));
                        }
                    
                        ResultSet rs2=c.s.executeQuery("select * from room where room_no='"+tfroom.getText()+"'");
                        while(rs2.next())
                        {
                            String price=rs2.getString("price");
                            int amountpaid=Integer.parseInt(price)-Integer.parseInt(tfpaid.getText());
                            tfpending.setText("" +amountpaid);
                        }
                        
                        
                        
                        
                        
                }catch(Exception e)
                {
                    e.printStackTrace();
                }
                
                }else if(ae.getSource()==update)
                {
                    String number=cid.getSelectedItem();
                    String room=tfroom.getText();
                      String time=tftime.getText();
                       String deposit=tfpaid.getText();
                       
                       try
                       {
                           Conn c=new Conn();
                          c.s.executeUpdate("update customer set room='"+room+"',time='"+time+"',deposit='"+deposit+"' where number='"+number+"'");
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
        new updatecheck();
    }}
