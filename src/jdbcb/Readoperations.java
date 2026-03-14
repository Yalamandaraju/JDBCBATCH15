package jdbcb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Readoperations {
public void getAllEmp() {
  try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcb15", "root", "root");
	Statement stmt=con.createStatement();
	ResultSet rs=stmt.executeQuery("select * from employee");
	while(rs.next()) {
		
	}
  } catch (ClassNotFoundException | SQLException e) {
	
	e.printStackTrace();
  }
}
public static void main(String[] args) {
	Readoperations r=new Readoperations();
	r.getAllEmp();
}
}
