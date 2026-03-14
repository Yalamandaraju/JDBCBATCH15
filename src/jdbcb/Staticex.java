package jdbcb;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Staticex {
public void saveEmployee() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection	con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1", "root", "root");
	    java.sql.Statement  stmt=con.createStatement();
	    int invertedRow=stmt.executeUpdate("insert into  firsttable(name,dept,age,salary)values('raju','java',22,1000)");
	    System.out.println(stmt);
	      
	} catch (ClassNotFoundException | SQLException e) {
		
		e.printStackTrace();
	}
}


public void saveUpdate() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection	con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1", "root", "root");
	    java.sql.Statement  stmt=con.createStatement();
	    int invertedRow=stmt.executeUpdate("update firsttable set name='class' where id=2;");
	    System.out.println(stmt);
	      
	} catch (ClassNotFoundException | SQLException e) {
		
		e.printStackTrace();
	}
}
public static void main(String[] args) {
	Staticex s=new Staticex();
	s.saveEmployee();
	s.saveUpdate();  
	
}
}