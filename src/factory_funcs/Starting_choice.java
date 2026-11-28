package factory_funcs;

import java.sql.SQLException;
import java.util.Scanner;
import borrower_details.Borrower_details;
import multi_install.Multi_installments;
import single_install.Single_installments;


public class Starting_choice {
	public static int getChoice(Scanner sc) {

        System.out.println("\n===== FINANCER ASSISTANT =====");
        System.out.println("1. Borrower Details");
        System.out.println("2. Update Existing Single Installment Status");
        System.out.println("3. Update Existing Multi Installment Status");
        System.out.println("4. Show All Existing Borrowers");
        System.out.println("0. Exit");

        System.out.print("Enter your choice: ");

        return sc.nextInt();
    }
	
	public static void startAccToChoice() throws SQLException{
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
			choice=getChoice(sc);
			switch(choice) {
				case 1 ->
					Borrower_details.fill_borrower_details();
				case 2 ->
					Single_installments.updateExistingLoan();
				case 3 ->
					Multi_installments.updateExistingLoan();
				case 4 ->
					Borrower_details.show_all_borrowers();
				case 0 ->
					System.out.println("Exit");
				default -> 
					System.out.println("Wrong Choice Entered");	
			}
		} while(choice!=0);
		
	}
	
}
