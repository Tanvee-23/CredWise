package JDBCC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnector {
	
	private Connection con;
	private static DbConnector instance = null;
	
	private DbConnector() throws SQLException{
		con = DriverManager.getConnection(
		        "jdbc:mysql://localhost:3306/javas_project",
		        "root",
		        "Goyal@2323"
		    );

		System.out.println("Database Connected Successfully");
	}
	
	public static synchronized DbConnector getInstance() throws SQLException {

	    if(instance == null) {
	        instance = new DbConnector();
	    }

	    return instance;
	}
	
	public Connection getConnection() {
        return con;
    }
	
	public void closeConnection() throws SQLException {
	    if (con != null && !con.isClosed()) {
	        con.close();
	    }
	}
	
}
