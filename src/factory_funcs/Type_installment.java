package factory_funcs;

import java.sql.SQLException;
import java.util.Scanner;

import multi_install.Multi_installments;
import single_install.Single_installments;

public class Type_installment {
	
	public static int getChoice(Scanner sc) {

        System.out.println("\n===== FOR NEW BORROWER =====");
        System.out.println("2. Create New Single Installment");
        System.out.println("3. Create New Multiple Installments");

        System.out.print("Enter your choice: ");

        return sc.nextInt();
    }
	
	public static void createInstallment() throws SQLException {
		
		Scanner sc=new Scanner(System.in);
		int choice=getChoice(sc);

		switch(choice) {
			case 2 ->
				Single_installments.createLoan();
			case 3 ->
				Multi_installments.createLoan();
			default ->
				System.out.println("Wrong Choice Entered");
		}
	}
}
