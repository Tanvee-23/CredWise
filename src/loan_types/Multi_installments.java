package loan_types;

import java.sql.SQLException;

import presentation.multi_install.CreateMultiInstallmentController;

public class Multi_installments implements Installments {

	public void createLoan() throws SQLException{
		CreateMultiInstallmentController controller=new CreateMultiInstallmentController();
		controller.createLoan();
	}

}
