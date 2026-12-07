package presentation;

import java.sql.SQLException;

import JDBCC.DbConnector;

public class Main {

	public static void main(String[] args) {
		try {
			Starting_choice.startAccToChoice();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			try {
				DbConnector.getInstance().closeConnection();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
