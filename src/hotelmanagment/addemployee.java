/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class addemployee extends JFrame implements ActionListener {
    JTextField tfname,tfage,tfsalary,tfphone,tfaadhar,tfemail;
    JRadioButton male,female;
   JComboBox valjob;
   JButton submit;
    addemployee()
    {
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
       
        
       JLabel name=new JLabel("Name:");
       name.setBounds(100,50,100,30);
       name.setFont(new Font("Raleway",Font.BOLD,20));
              add(name);
              
        tfname=new JTextField();
        tfname.setBounds(200,50,200,30);
        tfname.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfname);
        
          JLabel age=new JLabel("Age:");
       age.setBounds(100,100,100,30);
       age.setFont(new Font("Raleway",Font.BOLD,20));
              add(age);
              
               tfage=new JTextField();
        tfage.setBounds(200,100,200,30);
        tfage.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfage);
              
              
          JLabel gender=new JLabel("Gender:");
       gender.setBounds(100,150,100,30);
       gender.setFont(new Font("Raleway",Font.BOLD,20));
              add(gender);
              
               male=new JRadioButton("Male");
        male.setBounds(200,150,100,30);
        add(male);
        
        
          female=new JRadioButton("Female");
        female.setBounds(350,150,100,30);
        add(female);
        
        ButtonGroup gp=new ButtonGroup();
        gp.add(male);
        gp.add(female);
        
              
              
          
                JLabel job=new JLabel("Job:");
       job.setBounds(100,200,100,30);
     job.setFont(new Font("Raleway",Font.BOLD,20));
              add(job);
              
               String val[]={"Front Desk Clerks","Porters","HouseKeeping","KitchenStaff","Room Service","Accountant","Manager"};
         valjob=new JComboBox(val);
           valjob.setBounds(200,200,200,30);
        add(valjob);
              
              
              
              
                JLabel salary=new JLabel("Salary:");
   salary.setBounds(100,250,100,30);
       salary.setFont(new Font("Raleway",Font.BOLD,20));
              add(salary);
              
              
                tfsalary=new JTextField();
        tfsalary.setBounds(200,250,200,30);
        tfsalary.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfsalary);
              
                JLabel phone=new JLabel("Phone:");
      phone.setBounds(100,300,100,30);
      phone.setFont(new Font("Raleway",Font.BOLD,20));
              add(phone);
              
              
                tfphone=new JTextField();
        tfphone.setBounds(200,300,200,30);
        tfphone.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfphone);
              
                JLabel email=new JLabel("Email:");
       email.setBounds(100,350,100,30);
      email.setFont(new Font("Raleway",Font.BOLD,20));
              add(email);
              
              
              tfemail=new JTextField();
        tfemail.setBounds(200,350,200,30);
        tfemail.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfemail);
              
                JLabel aadhar=new JLabel("Aadhar:");
       aadhar.setBounds(100,400,100,30);
      aadhar.setFont(new Font("Raleway",Font.BOLD,20));
              add(aadhar);
              
              
               tfaadhar=new JTextField();
        tfaadhar.setBounds(200,400,200,30);
        tfaadhar.setFont(new Font("Raleway",Font.BOLD,18));
        add(tfaadhar);
              
        submit=new JButton("Submit");
        
        submit.setBounds(250,460,100,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
       add(submit);
        
       
       ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logooo.png"));
        Image i2=i1.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(450,80,300,300);
        add(label);
        
               setSize(800,600);
        setLocation(300,200);
        setVisible(true);
              
              
}
      public void actionPerformed(ActionEvent ae)
    {
    String name=tfname.getText();
    String age=tfage.getText();
    String salary=tfsalary.getText();
    String phone=tfphone.getText();
    String email=tfemail.getText();
    String aadhar=tfaadhar.getText();
     String gender=null;
    if(male.isSelected())
    {
        gender="Male";
    }
    else if(female.isSelected()){
        
        gender="Female";
                }
      String job=(String) valjob.getSelectedItem();
    if(name.equals(""))
    {
        JOptionPane.showMessageDialog(null,"name should not be empty");
        return;
    }
    try
    {
        Conn c=new Conn();
        String query="insert into emplo values('"+name+"','"+age+"','"+gender+"','"+job+"','"+email+"','"+aadhar+"','"+phone+"','"+salary + "')";
              c.s.executeUpdate(query);
    JOptionPane.showMessageDialog(null,"employee added succesfully");
    setVisible(false);
    }catch(Exception e)
    {
        e.printStackTrace();
    }}
    
    
    
    
    public static void main(String args[])
    {
        new addemployee();
    }
}
