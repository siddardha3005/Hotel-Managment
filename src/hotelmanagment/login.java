/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.*;
public class login extends JFrame implements ActionListener {
    JTextField username;
    JPasswordField password;
    JButton login,cancel;
    login()
    {
        setLayout(null);
           getContentPane().setBackground(Color.WHITE);
        
        JLabel user=new JLabel("Username:");
        user.setBounds(30,100,200,20);
        user.setFont(new Font("Raleway",Font.BOLD,20));
        add(user);
        
        username=new JTextField();
        username.setBounds(150,100,200,20);
        username.setFont(new Font("Raleway",Font.BOLD,18));
        add(username);
        
          JLabel pass=new JLabel("Password:");
        pass.setBounds(30,150,200,20);
        pass.setFont(new Font("Raleway",Font.BOLD,20));
        add(pass);
        
           password=new JPasswordField();
        password.setBounds(150,150,200,20);
        password.setFont(new Font("Raleway",Font.BOLD,18));
        add(password);
        
        login=new JButton("Login");
        login.setBounds(50,220,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        
        add(login);
        
          cancel=new JButton("Cancel");
        cancel.setBounds(200,220,100,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
         cancel.addActionListener(this);
        add(cancel);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logo2.png"));
        Image i2=i1.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(380,50,200,200);
        add(label);
        
        
        
        
        
        setSize(600,400);
        setVisible(true);
        setLocation(400,200);
        
        
        
        
}
    public void actionPerformed(ActionEvent ae)
    {
    if(ae.getSource()==login)
    {
        String user=username.getText();
        String pass=password.getText();
        try
        {
            
        Conn c=new Conn();
        String query="select * from login where username= '"+user+"' and password= '"+pass+"' ";
       ResultSet rs= c.s.executeQuery(query);
        if(rs.next())
        {
            setVisible(false);
            new dashboard();
        }else {
            JOptionPane.showMessageDialog(null,"Invalid username or password");
            setVisible(false);
        }
        }catch(Exception e)
        {
            e.printStackTrace();
        }
    }
     else if(ae.getSource()==cancel)
                {
                
                setVisible(false);
                
    }
    }
    public static void main(String args[])
    {
        new login();
    }}
