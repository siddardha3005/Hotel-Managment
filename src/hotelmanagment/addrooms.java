/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class addrooms extends JFrame implements ActionListener {
    
    JTextField tfroom,tfprice;
    JComboBox aval,aaval,aaaval;
    JButton addroom,cancel;
    addrooms()
    {
        setLayout(null);
           getContentPane().setBackground(Color.WHITE);
        JLabel heading=new JLabel("ADD ROOMS");
        heading.setBounds(150,40,200,30);
         heading.setFont(new Font("Raleway",Font.BOLD,20));
        add(heading);
        
           JLabel room=new JLabel("Room Number:");
      room.setBounds(50,100,200,30);
         room.setFont(new Font("Raleway",Font.PLAIN,18));
        add(room);
        
         tfroom=new JTextField();
        tfroom.setBounds(200,100,130,30);
        tfroom.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfroom);
        
        
          JLabel available=new JLabel("Available:");
       available.setBounds(50,150,200,30);
         available.setFont(new Font("Raleway",Font.PLAIN,18));
        add(available);
        
        String val[]={"Available","Occupied"};
         aval=new JComboBox(val);
           aval.setBounds(200,150,130,30);
        add(aval);
        
        
           JLabel status=new JLabel("Cleaning Status:");
       status.setBounds(50,200,200,30);
         status.setFont(new Font("Raleway",Font.PLAIN,18));
        add(status);
         String val2[]={"Cleaned","Not Cleaned"};
         aaval=new JComboBox(val2);
           aaval.setBounds(200,200,130,30);
        add(aaval);
        
       
           JLabel price=new JLabel("Price:");
       price.setBounds(50,250,200,30);
         price.setFont(new Font("Raleway",Font.PLAIN,18));
        add(price);
        
        
        tfprice=new JTextField();
        tfprice.setBounds(200,250,130,30);
        tfprice.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfprice);
        
           JLabel bed=new JLabel("Bed Type:");
      bed.setBounds(50,300,200,30);
        bed.setFont(new Font("Raleway",Font.PLAIN,18));
        add(bed);
        
        String val3[]={"Single Bed","Double Bed"};
         aaaval=new JComboBox(val3);
           aaaval.setBounds(200,300,130,30);
        add(aaaval);
        
        
      addroom=new JButton("Add Room");
        addroom.setBounds(60,380,100,30);
         addroom.setBackground(Color.BLACK);
        addroom.setForeground(Color.WHITE);
     addroom.addActionListener(this);
       add(addroom);
        
        cancel=new JButton("Cancel");
        cancel.setBounds(200,380,100,30);
       cancel.setBackground(Color.BLACK);
     cancel.setForeground(Color.WHITE);
     cancel.addActionListener(this);
       add(cancel);
       
       
         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logo7.png"));
        Image i2=i1.getImage().getScaledInstance(300,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(350,80,300,250);
        add(label);
        
        
        
        
        
        
        
        
        
        
        
        setSize(700,500);
        setVisible(true);
        setLocation(400,200);
        
        
}
     public void actionPerformed(ActionEvent ae)
    {
    
    if(ae.getSource()==addroom)
    {
        String roomnumber=tfroom.getText();
         String availability=(String) aval.getSelectedItem();
     String status=(String) aaval.getSelectedItem();
     String price=tfprice.getText();
        String bedtype=(String) aaaval.getSelectedItem();
    
    try
    {
        Conn c=new Conn();
         String query="insert into room values('"+roomnumber+"','"+availability+"','"+status+"','"+price+"','"+bedtype+"')";
              c.s.executeUpdate(query);
    JOptionPane.showMessageDialog(null,"room added succesfully");
    setVisible(false);
        
        
    }catch(Exception e)
    {
     e.printStackTrace();
    }
    }
    }
       public static void main(String args[])
    {
        new addrooms();
    }
}
    
    
    
    
    
    
  
    
    
 
