import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Practice1 {
       public void ravi() {
    	    Connection co=Practice.getConnection();
    	    try {
    	    PreparedStatement pest = co.prepareStatement("insert into employee(name,salary,dept)values(?,?,?) ");
				 pest.setString(1, "name");
                 pest.setString(2, "salary");
                 pest.setString(1, "dept");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    	                     
       }
       public void employee() {
   	    Connection co=Practice.getConnection();
   	    try {
   	    PreparedStatement pest = co.prepareStatement("insert into employee(name,salary,dept)values(?,?,?) ");
				 pest.setString(1, "name");
                pest.setString(2, "salary");
                pest.setString(1, "dept");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
   	                     
      }
       
}
