package presentation.multi_install;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

import dto.MultiInstallmentDTO;
import service.MultiInstallmentService;

public class CreateMultiInstallmentController {

	public void createLoan() throws SQLException {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the mobile number: ");
		String mobile = sc.nextLine().trim();

		System.out.print("Enter the amount for loan: ");
		int amount_given = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter the Amount To Return: ");
		int amount_to_return = sc.nextInt();
		sc.nextLine();

		System.out.println("Interest (%): ");
		int interest = sc.nextInt();

		System.out.print("Number of installments: ");
		int num_installments = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter the Collateral Type: ");
		String collateral_type = sc.nextLine();

		System.out.println("Enter the information for collateral: ");
		String collateral_info = sc.nextLine();


		MultiInstallmentDTO.Builder builder = new MultiInstallmentDTO.Builder().setMobile(mobile)
				.setAmountGiven(amount_given).setAmountToReturn(amount_to_return).setInterest(interest)
				.setNumInstallments(num_installments).setCollateralType(collateral_type)
				.setCollateralInfo(collateral_info);


		for (int i = 1; i <= num_installments; i++) {

			System.out.println("---------- " + i + " installment ---------");

			System.out.println("Enter the Loan Amount: ");
			int amount = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter the Due date (YYYY-MM-DD): ");
			LocalDate dueDate = LocalDate.parse(sc.nextLine());

			builder.addInstallment(amount, dueDate);
		}

		MultiInstallmentDTO loan = builder.build();

		MultiInstallmentService.saveLoan(loan);

		System.out.println("Multi Installment Records Saved Successfully!");
	}
}
