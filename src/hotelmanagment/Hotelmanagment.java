
package hotelmanagment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Hotelmanagment extends JFrame implements ActionListener {
Hotelmanagment()
{
    
  setLocation(100,50);
    ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("images/logo.png"));
    JLabel image=new JLabel(i1);
    image.setBounds(0,0,1200,850);
    add(image);
    
    JLabel text=new JLabel("HOTEL MANAGMENT SYSTEM");
    text.setBounds(20,600,1000,40);
    text.setForeground(Color.WHITE);
    text.setFont(new Font("serif",Font.PLAIN,50));
    image.add(text);
    
    JButton next=new JButton("NEXT");
    next.setBounds(1000,600,100,40);
    next.setBackground(Color.WHITE);
    next.setForeground(Color.PINK);
    
      next.setFont(new Font("serif",Font.PLAIN,20));
      next.addActionListener(this);
    image.add(next);
    
    setSize(1200,850);
    setVisible(true);
  while(true)
  {
      text.setVisible(false);
      try
      {
          Thread.sleep(500);
      }catch(Exception e)
      {
          e.printStackTrace();
      }
       text.setVisible(true);
       try
       {
           
          Thread.sleep(500);
      }catch(Exception e)
      {
          e.printStackTrace();
      }
  }
    
}

public void actionPerformed(ActionEvent ae)
    {
        setVisible(false);
        new login();
        
        
    }

       public static void main(String[] args) {
      new Hotelmanagment();
    }
    
}
