package presentation.single_install;

import java.sql.SQLException;
import java.util.Scanner;

import service.SingleInstallmentService;

public class UpdateSingleInstallmentController {

public static void updateExistingLoan() throws SQLException {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Write the Mobile Number :-");
        String mobile = sc.nextLine();

        boolean updated = SingleInstallmentService.updateExistingLoan(mobile);

        if (updated)
            System.out.println("Loan Updated Successfully");
        else
            System.out.println("No Such Borrower Exists");
	}
	
}
