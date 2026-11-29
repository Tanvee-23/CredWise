package single_install;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

import JDBCC.DbConnector;
import factory_funcs.Installments;

public class Single_installments implements Installments{
	
	public static void updateExistingLoan() throws SQLException {
		
		Connection con = DbConnector.getInstance().getConnection();
		
		 System.out.println("Write the Mobile Number :-");
		 Scanner sc = new Scanner(System.in);
		 String mobile= sc.nextLine();
		 
		 PreparedStatement pst=con.prepareStatement("update single_installment set status=1 where mobile=?");
		 pst.setString(1, mobile);
		 
		 int rows=pst.executeUpdate();
		 if(rows>0)
				System.out.println("Loan Updated Successfully");
			else
				System.out.println("No Such Borrower Exists");
		 
		 pst.close();
		 con.close();
		 sc.close();
	}
	
	public static int calculateTotalPayable(int amt_given,int interest,int time) {
		int si = (amt_given*interest*time)/(100*12);
		int amt_to_be_return=amt_given+si;
		return amt_to_be_return;
	 }
	
	public static void saveLoan(String mobile,int amt_given,LocalDate dob,LocalDate dor,int interest,String collatoralType,String collatoralInformation,int time) throws SQLException {
		Connection con = DbConnector.getInstance().getConnection();
		
		String str="INSERT INTO single_installment (mobile, amt_given, dob, dor, interest, amt_to_be_return, collatoral_type, collatoral_information) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		PreparedStatement pst=con.prepareStatement(str);
		pst.setString(1,mobile);
		pst.setInt(2,amt_given);
		pst.setDate(3, java.sql.Date.valueOf(dob));
		pst.setDate(4, java.sql.Date.valueOf(dor));
		pst.setInt(5,interest);
		pst.setInt(6,calculateTotalPayable(amt_given, interest, time));
		pst.setString(7,collatoralType);
		pst.setString(8,collatoralInformation);
		
		int rows=pst.executeUpdate();
		if(rows>0)
			System.out.println("Single Installment Records Saved Successfully");
		else
			System.out.println("Insertion Failed");
		pst.close();
		con.close();
	}
	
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
		 
		 System.out.println("Enter the Collatoral Type: ");
		 String collatoralType = sc.next();
		 sc.nextLine();
		 
		 System.out.println("Enter the information for collatoral: ");
		 String collatoralInformation=sc.nextLine();
		 int time = (int) ChronoUnit.MONTHS.between(dob, dor);
		 
		 saveLoan(mobile,amt_given,dob,dor,interest,collatoralType,collatoralInformation,time);
		 sc.close();
		 
		 
	}
}
