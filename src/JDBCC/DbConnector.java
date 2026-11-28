package JDBCC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnector {
	
	private static Connection con=null;
	
	private DbConnector() {
	}

	public static synchronized void connectToMySQL() throws SQLException {
		try {
			if(con==null) {
				con=DriverManager.getConnection("jdbc:mysql://localhost:3306/javas_project", "root", "Goyal@2323");
			}
			System.out.println("Database Connected Succcessfully");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static synchronized Connection getInstance() throws SQLException {
		return con;
	}
	
}
