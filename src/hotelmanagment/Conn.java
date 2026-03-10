package hotelmanagment;

import java.sql.*;

public class Conn {
Connection c;
   Statement s;
  
    public Conn()
    {
        
        try
        {
            
                    Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql:///hotel","root","root" );
			
                       s=c.createStatement();
                       
	}catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}

