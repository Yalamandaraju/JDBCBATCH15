import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class clearData {
public void raju() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection	c=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcb15", "root","root");
	    Statement st =c.createStatement();
	    int insertedRow=st.executeUpdate("insert into employee (name,salary,dept)values('raaa',440000,'java')");
	               
	               System.out.println("insertedRow"+insertedRow);
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
public void ravi() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcb15","root","root");
		  Statement d=c.createStatement();
		         int formate=d.executeUpdate("insert into employee ");
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
   
public static void main(String[] args) {
	clearData cd=new clearData();
	cd.raju();
}
}
