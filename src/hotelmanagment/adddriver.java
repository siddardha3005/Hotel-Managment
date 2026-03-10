/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class adddriver extends JFrame implements ActionListener{
    
    JTextField tfname,tfage,tfcompany,tfmodel,tflocation;
    JComboBox aval;
    JButton adddriver,cancel;
    adddriver()
    {
        setLayout(null);
           getContentPane().setBackground(Color.WHITE);
        JLabel heading=new JLabel("ADD DRIVERS");
        heading.setBounds(150,40,200,30);
         heading.setFont(new Font("Raleway",Font.BOLD,20));
        add(heading);
        
           JLabel name=new JLabel("Name:");
      name.setBounds(50,100,200,30);
         name.setFont(new Font("Raleway",Font.PLAIN,18));
        add(name);
        
         tfname=new JTextField();
        tfname.setBounds(200,100,130,30);
        tfname.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfname);
        
        JLabel age=new JLabel("Age:");
       age.setBounds(50,150,200,30);
       age.setFont(new Font("Raleway",Font.PLAIN,18));
              add(age);
              
               tfage=new JTextField();
        tfage.setBounds(200,150,130,30);
        tfage.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfage);
                JLabel company=new JLabel("Car Company:");
       company.setBounds(50,200,200,30);
       company.setFont(new Font("Raleway",Font.PLAIN,18));
              add(company);
              
               tfcompany=new JTextField();
        tfcompany.setBounds(200,200,130,30);
        tfcompany.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfcompany);
        
        
          JLabel model=new JLabel("Car Model:");
       model.setBounds(50,250,200,30);
      model.setFont(new Font("Raleway",Font.PLAIN,18));
              add(model);
              
               tfmodel=new JTextField();
       tfmodel.setBounds(200,250,130,30);
        tfmodel.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfmodel);
        
        
    
          JLabel available=new JLabel("Available:");
       available.setBounds(50,300,200,30);
         available.setFont(new Font("Raleway",Font.PLAIN,18));
        add(available);
        
        String val[]={"Available","Not Available"};
         aval=new JComboBox(val);
           aval.setBounds(200,300,130,30);
        add(aval);
        
       
           JLabel location=new JLabel("Location:");
       location.setBounds(50,350,200,30);
         location.setFont(new Font("Raleway",Font.PLAIN,18));
        add(location);
        
        
        tflocation=new JTextField();
        tflocation.setBounds(200,350,130,30);
        tflocation.setFont(new Font("Raleway",Font.BOLD,18));
        add(tflocation);
        
      
        
        
      adddriver=new JButton("Add Driver");
        adddriver.setBounds(60,400,100,30);
         adddriver.setBackground(Color.BLACK);
        adddriver.setForeground(Color.WHITE);
     adddriver.addActionListener(this);
       add(adddriver);
        
        cancel=new JButton("Cancel");
        cancel.setBounds(200,400,100,30);
       cancel.setBackground(Color.BLACK);
     cancel.setForeground(Color.WHITE);
    cancel.addActionListener(this);
    
       add(cancel);
       
       
         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/car1.png"));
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
    
    if(ae.getSource()==adddriver)
    {
        String name=tfname.getText();
      String age=tfage.getText();
       String company=tfcompany.getText();
        String model=tfmodel.getText();
         String availability=(String) aval.getSelectedItem();
     String location=tflocation.getText();
    
    
    try
    {
        Conn c=new Conn();
         String query="insert into driver values('"+name+"','"+age+"','"+company+"','"+model+"','"+availability+"','"+location+"')";
              c.s.executeUpdate(query);
    JOptionPane.showMessageDialog(null,"Driver added succesfully");
    setVisible(false);
        
        
    }catch(Exception e)
    {
     e.printStackTrace();
    }
    }
    }
    
    
    
    
    
    
    
    
       public static void main(String args[])
    {
        new adddriver();
    }
}
    
    
    
    
    
    
  
    
    
 
