package loan_types;
import java.sql.SQLException;

import presentation.single_install.CreateSingleInstallmentController;

public class Single_installments implements Installments{
	
	public void createLoan() throws SQLException {

	    CreateSingleInstallmentController controller =
	        new CreateSingleInstallmentController();

	    controller.createLoan();
	}
	
}
