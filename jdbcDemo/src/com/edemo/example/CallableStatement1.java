package com.edemo.example;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CallableStatement1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.jdbc.Driver");
		String s="jdbc:mysql://localhost:3306/Batch_6pm";
		String user="root";
		String pass="Shambhavi@05";
		int id=2;
		Connection con=DriverManager.getConnection(s,user,pass);
		CallableStatement  cs = con.prepareCall("{call p1(?,?)}");
		cs.setInt(2, id);

		ResultSet rs=cs.executeQuery();
		while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString(2)); //here getInt(1) is index position of id and getString(2) is index position of name
			}
	}

}
