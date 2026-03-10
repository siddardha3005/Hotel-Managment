/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.sql.*;
import java.util.Date;
import java.awt.event.*;
 public class addcustomer extends JFrame implements ActionListener{
     JComboBox aval;
     JRadioButton male,female;
     Choice croom;
     JLabel tftime;
     JButton add,back;
     JTextField tfnumber,tfcountry,tfdeposit;
    addcustomer()
    {
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel text=new JLabel("New Customer Form");
        text.setBounds(150,40,200,30);
         text.setFont(new Font("Raleway",Font.BOLD,20));
        add(text);
        
         JLabel id=new JLabel("Id:");
       id.setBounds(50,100,200,25);
        id.setFont(new Font("Raleway",Font.PLAIN,18));
        add(id);
        
        String val[]={"Aadhar Card","Passport","Voter-ID","Driving License"};
         aval=new JComboBox(val);
           aval.setBounds(200,100,130,25);
        add(aval);
        
        
         JLabel number=new JLabel("Number:");
       number.setBounds(50,150,200,25);
        number.setFont(new Font("Raleway",Font.PLAIN,18));
        add(number);
        
         tfnumber=new JTextField();
        tfnumber.setBounds(200,150,130,25);
         tfnumber.setFont(new Font("Raleway",Font.PLAIN,14));
        add(tfnumber);
        
         JLabel gender=new JLabel("Gender:");
       gender.setBounds(50,200,200,25);
       gender.setFont(new Font("Raleway",Font.PLAIN,18));
       
              add(gender);
              
               male=new JRadioButton("Male");
        male.setBounds(200,200,100,25);
        male.setBackground(Color.WHITE);
        add(male);
        
        
          female=new JRadioButton("Female");
        female.setBounds(300,200,100,25);
         female.setBackground(Color.WHITE);
        add(female);
        
        ButtonGroup gp=new ButtonGroup();
        gp.add(male);
        gp.add(female);
        
        JLabel country=new JLabel("Country:");
       country.setBounds(50,250,200,25);
        country.setFont(new Font("Raleway",Font.PLAIN,18));
        add(country);
        
         tfcountry=new JTextField();
        tfcountry.setBounds(200,250,130,25);
         tfcountry.setFont(new Font("Raleway",Font.PLAIN,14));
        add(tfcountry);
        
     
        JLabel time=new JLabel("Checkin Time:");;
        time.setBounds(50,300,200,25);
        time.setFont(new Font("Raleway",Font.PLAIN,18));

add(time);

Date date=new Date();

    tftime=new JLabel("" + date);
        tftime.setBounds(200,300,200,25);
        tftime.setFont(new Font("Raleway",Font.PLAIN,14));

add(tftime);

    JLabel room=new JLabel("Room Number:");
     room.setBounds(20,350,200,25);
      room.setFont(new Font("Raleway",Font.PLAIN,18));
        add(room);
        
        croom=new Choice();
        try
        {
            
            Conn c=new Conn();
            String query="select * from room where availability='Available'";
            ResultSet rs=c.s.executeQuery(query);
            while(rs.next())
            {
                croom.add((rs.getString("room_no")));
            }
            
        }catch(Exception e)
        {
            e.printStackTrace();
        }
croom.setBounds(220,350,130,25);
add(croom);







        JLabel deposit=new JLabel("Deposit:");
       deposit.setBounds(50,400,200,25);
        deposit.setFont(new Font("Raleway",Font.PLAIN,18));
        add(deposit);
        
       tfdeposit=new JTextField();
        tfdeposit.setBounds(200,400,130,25);
         tfdeposit.setFont(new Font("Raleway",Font.PLAIN,14));
        add(tfdeposit);


add=new JButton("Add");
        add.setBounds(60,450,100,30);
         add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
     add.addActionListener(this);
     
       add(add);
        
        back=new JButton("Back");
        back.setBounds(200,450,100,30);
      back.setBackground(Color.BLACK);
    back.setForeground(Color.WHITE);
  back.addActionListener(this);
    
       add(back);
ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/per.png"));
        Image i2=i1.getImage().getScaledInstance(300,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(420,80,300,250);
        add(label);
        






        setBounds(350,200,800,550);
        setVisible(true);
        
        
        
        
        
    }
    
    public void actionPerformed(ActionEvent ae)
    {
    
    if(ae.getSource()==add)
    {
      String id=(String) aval.getSelectedItem();
    
      String number=tfnumber.getText();
    String gender=null;
    if(male.isSelected())
    {
        gender="Male";
    }
    else if(female.isSelected()){
        
        gender="Female";
                }
     String country=tfcountry.getText();
      String room=croom.getSelectedItem();
       String time=tftime.getText();
        String deposit=tfdeposit.getText();
    
    try
    {
        Conn c=new Conn();
        String query1="insert into customer values('"+id+"','"+number+"','"+gender+"','"+country+"','"+time+"','"+room+"','"+deposit+"')";
        String query2="update room set availability='Occupied' where room_no='"+room+"'";
              c.s.executeUpdate(query1);
              c.s.executeUpdate(query2);
    JOptionPane.showMessageDialog(null,"New user added succesfully");
    setVisible(false); 
        new reception();
        
        
    
        
    }catch(Exception e)
    {
        e.printStackTrace();
    }
    }else if(ae.getSource()==back)
    {
        setVisible(false);
        new reception();
    }
    }
        public static void main(String args[])
        {
            new addcustomer();
        }
}
