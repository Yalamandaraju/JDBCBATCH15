package jdbcb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcutil {
public static Connection getConnection() {
	Connection con=null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcb15", "root", "root");
	} catch (ClassNotFoundException | SQLException e) {

		e.printStackTrace();
	}
	return con;
}
}
