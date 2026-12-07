package presentation.borrowers;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

import dto.BorrowerDTO;
import loan_types.Installments;

public class CreateBorrowerController {

	public static void fill_borrower_details() throws SQLException {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("\n========== ENTER BORROWER DETAILS ==========");

	    System.out.print("Enter Borrower Name : ");
	    String name = sc.nextLine();

	    System.out.print("Enter Address : ");
	    String address = sc.nextLine();

	    System.out.print("Enter City : ");
	    String city = sc.nextLine();
	    
	    System.out.print("Enter Mobile Number : ");
	    String mobile = sc.nextLine();

	    System.out.print("Enter Date of Borrowing (YYYY-MM-DD) : ");
	    LocalDate local = LocalDate.parse(sc.nextLine());
	    java.sql.Date dob = java.sql.Date.valueOf(local);

	    System.out.print("Enter Alternate Contact : ");
	    String alt_contact = sc.nextLine();

	    System.out.print("Enter Guarantor Name : ");
	    String guarantor_name = sc.nextLine();

	    System.out.print("Enter Guarantor Contact : ");
	    String contact = sc.nextLine();

	    System.out.print("Enter Occupation : ");
	    String occupation = sc.nextLine();

	    System.out.print("Enter Annual Income : ");
	    String annual_income = sc.nextLine();

	    System.out.print("Enter Work Address : ");
	    String work_add = sc.nextLine();

	    System.out.print("Enter Additional Information : ");
	    String info = sc.nextLine();

	    BorrowerDTO borrower = new BorrowerDTO.Builder()
	            .setName(name)
	            .setAddress(address)
	            .setCity(city)
	            .setMobile(mobile)
	            .setDob(dob)
	            .setAltContact(alt_contact)
	            .setGuarantorName(guarantor_name)
	            .setContact(contact)
	            .setOccupation(occupation)
	            .setAnnualIncome(annual_income)
	            .setWorkAdd(work_add)
	            .setInfo(info)
	            .build();

	    service.BorrowerService.saveBorrower(borrower);
	    
	    System.out.println("Borrower Details Saved Successfully!");
	    
        Installments obj=factory_funcs.Type_installment.createInstallment();
        if(obj!=null) {
        	obj.createLoan();
        }
	}
	
	
	
}
