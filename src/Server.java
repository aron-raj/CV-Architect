import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Server {
	static Connection con;
	static Statement st;
	ResultSet res;
	
	public static Connection startServer() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
    	System.out.println("Database connection started.");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/resume", "aronraj", "@1r2o3n45M");
		st = con.createStatement();
		System.out.println("Connection established .");
		return con;
	}
}

