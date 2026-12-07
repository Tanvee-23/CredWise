package presentation.single_install;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

import dto.SingleInstallmentDTO;
import service.SingleInstallmentService;

public class CreateSingleInstallmentController {

	public void createLoan() throws SQLException {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the mobile number: ");
		 String mobile=sc.next().trim();
		 
		 System.out.println("Enter the amount for loan: ");
		 int amt_given=sc.nextInt();
		 sc.nextLine();

		 System.out.print("Enter Date Of Borrowing (YYYY-MM-DD): ");
		 LocalDate dob = LocalDate.parse(sc.nextLine());
		 
		 System.out.print("Enter Date Of Return (YYYY-MM-DD): ");
		 LocalDate dor = LocalDate.parse(sc.nextLine());
		 
		 System.out.println("Interest (%): ");
		 int interest = sc.nextInt();
		 sc.nextLine();
		 
		 System.out.println("Enter the Collatoral Type: ");
		 String collatoralType = sc.next();
		 sc.nextLine();
		 
		 System.out.println("Enter the information for collatoral: ");
		 String collatoralInformation=sc.nextLine();
		 
		 SingleInstallmentDTO loan = new SingleInstallmentDTO.Builder()
	                .setMobile(mobile)
	                .setAmtGiven(amt_given)
	                .setDob(dob)
	                .setDor(dor)
	                .setInterest(interest)
	                .setCollatoralType(collatoralType)
	                .setCollatoralInformation(collatoralInformation)
	                .build();

	    SingleInstallmentService.saveLoan(loan);
	    
	    System.out.println("Single Installment Records Saved Successfully!");
		 
		 
	}
	
}
