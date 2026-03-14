import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Practice {
public static Connection getConnection() {
	Connection co=null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		co=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcb15", "root", "root");
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
	return co;
}
}
