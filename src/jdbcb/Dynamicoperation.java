package jdbcb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Set;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.stream.LongStream.LongMapMultiConsumer;

public class Dynamicoperation {
	
  public void saveemployee(String name,String dept,long salary) throws SQLException {
    Connection con=jdbcutil.getConnection();

    try {
	PreparedStatement pdst=con.prepareStatement("insert into employee(name,dept,salary)values(?,?,?)");
	pdst.setString(1, name);
	pdst.setString(2, dept);
	pdst.setLong(3, salary);
	int insertedRows=pdst.executeUpdate();
	System.out.println("insertedRows"+insertedRows);
    }  catch (SQLException e) {
     	e.printStackTrace();
   }finally {
	con.close();
  }
    }
  public void updateemployee(String name,String dept) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("update employee set name=?,dept=? where id=2");
		pdst.setString(1, name);
		pdst.setString(2, dept);
	
	int updateRows=pdst.executeUpdate();
		System.out.println("update"+updateRows);
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  public void delectemployee(int id) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("delete from employee where id=?");
		
		    pdst.setInt(1,id);
	
	int delectRows=pdst.executeUpdate();
		System.out.println("update"+delectRows);
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  
  public void Andemployee(String dept1,long salary1) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select * from employee where dept=? and salary=?");
		
		    pdst.setString(1, dept1);
		    pdst.setLong(2, salary1);
	
	     ResultSet rs=pdst.executeQuery();
	     System.out.println(rs);
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  
  public void Betweenemployee(long salary,long salary1) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select name,salary from employee  where salary between ? and salary=?");
		
		    pdst.setLong(1, salary);
		    pdst.setLong(2, salary1);
		   
	
	     ResultSet rs=pdst.executeQuery();
	     
			while(rs.next()) {
				int id=rs.getInt(1);
				String name=rs.getString(2);//to read the data we can use the getters.
				String dept=rs.getString(3);
				
				String city=rs.getString(5);
				System.out.println("id:: "+id+" name:: "+name+" dept:: "+dept+" city:: "+city);
			}
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  public void ReadbyDeptemployee(String dept1) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select * from employee  where dept=?");
		
		    pdst.setString(1, dept1);
	     ResultSet rs=pdst.executeQuery();
	     
			if(rs.next()) {
				int id=rs.getInt(1);
				String name=rs.getString(2);//to read the data we can use the getters.
				
				long salary=rs.getLong(3);
				String dept=rs.getString(4);
				System.out.println("id:: "+id+" name:: "+name+" dept:: "+dept+" salary:: "+salary);
			}
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  public void likeemployee(String like) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select * from employee where name like ?");
		
		    pdst.setString(1, like);
	     ResultSet rs=pdst.executeQuery();
	     
			if(rs.next()) {
				
				String name=rs.getString(2);//to read the data we can use the getters.
				int id=rs.getInt(1);
				long salary=rs.getLong(3);
				String dept=rs.getString(4);
				System.out.println("id:: "+id+" name:: "+name+" dept:: "+dept+" salary:: "+salary);
			}
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  public void orderbyemployee(long salary) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select * from employee order by salary =? Asc");
		
		    pdst.setLong(1, salary);
	     ResultSet rs=pdst.executeQuery();
	     
			if(rs.next()) {
				
				long salary1=rs.getLong(1);
				String name=rs.getString(2);//to read the data we can use the getters.
				int id=rs.getInt(1);
				
				String dept=rs.getString(4);
				System.out.println("id:: "+id+" name:: "+name+" dept:: "+dept+" salary:: "+salary);
			}
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }

  public void orderbyemployee1(long salary) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select * from employee order by salary =? Asc");
		
		    pdst.setLong(1, salary);
	     ResultSet rs=pdst.executeQuery();
	     
			if(rs.next()) {
				
				long salary1=rs.getLong(1);
				String name=rs.getString(2);//to read the data we can use the getters.
				int id=rs.getInt(1);
				
				String dept=rs.getString(4);
				System.out.println("id:: "+id+" name:: "+name+" dept:: "+dept+" salary:: "+salary);
			}
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }
  
  public void groupbyemployee1(String dept) throws SQLException {
	    Connection con=jdbcutil.getConnection();

	    try {
		PreparedStatement pdst=con.prepareStatement("select dept, min(salary),max(salary),avg(salary),sum(salary),count(salary) from employee group by dept;  ");
		
		
		    pdst.setLong(1, salary);
	     ResultSet rs=pdst.executeQuery();
	     
			if(rs.next()) {
				
				long salary1=rs.getLong(3);
				String name=rs.getString(2);//to read the data we can use the getters.
				int id=rs.getInt(1);
				
				String dept=rs.getString(4);
				System.out.println("id:: "+id+" name:: "+name+" dept:: "+dept+" salary:: "+salary);
			}
	    }  catch (SQLException e) {
	     	e.printStackTrace();
	   }finally {
		con.close();
	  }
	    }


  
  
  public static void main(String[] args) throws SQLException {
	  Dynamicoperation  d=new Dynamicoperation();
	 // d.saveemployee("sai", "java", 150000);
	 // d.updateemployee("sesi","froendEnd");
	 // d.delectemployee(2);
	  //d.Andemployee("python", 30000);
	  //d.Betweenemployee(10000, 30000);
	  //d.ReadbyDeptemployee("java");
	 // d. likeemployee("%u%");
	  d.orderbyemployee1(10000);
	  //d.groupbyemployee1(1000);
}
  }

