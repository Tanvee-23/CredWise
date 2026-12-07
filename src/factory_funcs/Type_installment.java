package factory_funcs;

import java.sql.SQLException;
import java.util.Scanner;

import loan_types.Installments;
import loan_types.Multi_installments;
import loan_types.Single_installments;

public class Type_installment {
	
	public static int getChoice(Scanner sc) {

        System.out.println("\n===== FOR NEW BORROWER =====");
        System.out.println("2. Create New Single Installment");
        System.out.println("3. Create New Multiple Installments");

        System.out.print("Enter your choice: ");

        return sc.nextInt();
    }
	
	public static Installments createInstallment() throws SQLException {
		
		Scanner sc=new Scanner(System.in);
		int choice=getChoice(sc);

		switch(choice) {
			case 2 :
				 return new Single_installments();
			case 3 :
				 return new Multi_installments();
			default :
				System.out.println("Invalid Choice");
				return null;
		}
	}
}
