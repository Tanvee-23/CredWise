//import java.sql.SQLException;

import JDBCC.DbConnector;
import factory_funcs.Starting_choice;

public class Main {

	public static void main(String[] args) {
		try {
			DbConnector.connectToMySQL();
			Starting_choice.startAccToChoice();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
