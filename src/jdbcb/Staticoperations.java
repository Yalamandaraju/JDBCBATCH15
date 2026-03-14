package jdbcb;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Staticoperations {
	
public void saveemployee() throws SQLException, ClassNotFoundException {
	
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcb15","root","root");
		Statement stmt =con.createStatement();
		int insertedRow=stmt.executeUpdate("insert into employee(name,salary,dept)values('raju',10000,'java')");
		
		         System.out.println("raju is a boy");
	}
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Staticoperations s=new Staticoperations();
		s.saveemployee();
	}

}

