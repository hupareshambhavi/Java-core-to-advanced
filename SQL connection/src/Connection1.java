import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Connection1 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo","root","Shambhavi@05");
		Statement stmt=con.createStatement();
		String sql="select id,name,dept from students";
		ResultSet rs=stmt.executeQuery(sql);
		
		while(rs.next()) {
			
			System.out.println(rs.getInt(1)+" "+rs.getString("name"));
			System.out.println(rs.getString("name"));
			//System.out.println(rs.getString("city"));
			System.out.println(rs.getString("dept"));
		}
	}

}
