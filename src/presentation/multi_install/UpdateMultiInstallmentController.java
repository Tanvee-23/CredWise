package presentation.multi_install;

import java.sql.SQLException;
import java.util.Scanner;

import service.MultiInstallmentService;

public class UpdateMultiInstallmentController {

    public static void updateExistingLoan() throws SQLException {

        Scanner sc = new Scanner(System.in);

        System.out.println("Write the Mobile Number Whose Loan To Update :-");
        String mobile = sc.nextLine();

        boolean updated = MultiInstallmentService.updateExistingLoan(mobile);

        if (updated) {
            System.out.println("Installment Updated Successfully!");
        }
        else {
            System.out.println("No Pending Installment Found.");
        }
    }
}