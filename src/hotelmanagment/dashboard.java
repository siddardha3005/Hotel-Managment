/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class dashboard extends JFrame implements ActionListener{
    dashboard()
    {
        setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logo3.png"));
        Image i2=i1.getImage().getScaledInstance(1550,1000,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1550,1000);
        add(image);
        
        JLabel text=new JLabel("MARIOT GROUP WELCOMES YOU");
        text.setBounds(450,100,700,40);
         text.setFont(new Font("Raleway",Font.BOLD,40));
        
        image.add(text);
        
        JMenuBar mb=new JMenuBar();
        mb.setBounds(0,0,1550,30);
        image.add(mb);
        
        JMenu hotel=new JMenu("HOTEL MANAGMENT");
        hotel.setForeground(Color.RED);
        mb.add(hotel);
        
        JMenuItem reception=new JMenuItem("RECEPTION");
         reception.addActionListener(this);
        hotel.add(reception);
        
          JMenu admin=new JMenu("ADMIN");
        admin.setForeground(Color.BLUE);
        mb.add(admin);
        
           JMenuItem employee=new JMenuItem("ADD EMPLOYEE");
            employee.addActionListener(this);
        admin.add(employee);
         JMenuItem rooms=new JMenuItem("ADD ROOMS");
          rooms.addActionListener(this);
        admin.add(rooms);
         JMenuItem drives=new JMenuItem("ADD DRIVERS");
          drives.addActionListener(this);
        admin.add(drives);
        
        setSize(1550,1000);
        setVisible(true);
        
}
    public void actionPerformed(ActionEvent ae)
    {
    if(ae.getActionCommand().equals("ADD EMPLOYEE"))
    {
        new addemployee();
    
    
    }else if(ae.getActionCommand().equals("ADD ROOMS"))
    {
        new addrooms();
    }else if(ae.getActionCommand().equals("ADD DRIVERS"))
    {
        new adddriver();
    
    }else if(ae.getActionCommand().equals("RECEPTION"))
        
    {
        new reception();
    
    
    }
    }
    public static void main(String args[])
    {
        new dashboard();
    }
}
