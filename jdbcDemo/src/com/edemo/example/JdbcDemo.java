package com.edemo.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;



public class JdbcDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Batch_6pm","root","Shambhavi@05");
		Statement stmt=con.createStatement();
		//String sql="select id,name,city,dept from studentdata";
		//stmt.executeUpdate("delete from studentdata where id=1");
		//stmt.executeUpdate("update studentdata set city='Hyd',dept='Electrical' where id=2");
		//System.out.print("Record Deleted");
		stmt.executeUpdate("insert into studentdata values(1,'Ram','Pune','Mech')");
		//ResultSet rs=stmt.executeQuery(sql);
		
		//while(rs.next()) {
			
			//System.out.println(rs.getInt(1)+" "+rs.getString("name"));
			//System.out.println(rs.getString("name"));
			//System.out.println(rs.getString("city"));
			//System.out.println(rs.getString("dept"));
		//}

	}

}
