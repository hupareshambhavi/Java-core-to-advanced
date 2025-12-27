package com.edemo.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//PreparedStatement is used to pass parameters in query
public class PreparedStatement1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.jdbc.Driver");
		String s="jdbc:mysql://localhost:3306/Batch_6pm";
		String user="root";
		String pass="Shambhavi@05";
		Connection con=DriverManager.getConnection(s,user,pass);
		//PreparedStatement ps=con.prepareStatement("select id,name from studentdata where id=?");//this is used give output query 
		PreparedStatement ps=con.prepareStatement("delete from studentdata where id=?");//...this is used to give delete query
		
		ps.setInt(1, 3);
		ps.executeUpdate();//...this is used to delete query
		System.out.print("Record deleted");
		//ResultSet rs=ps.executeQuery();//this is used to simply show the table
		//while(rs.next()) {
		//	System.out.println(rs.getInt(1)+" "+rs.getString(2)); //here getInt(1) is index position of id and getString(2) is index position of name
		//}
		
		

	}

}
