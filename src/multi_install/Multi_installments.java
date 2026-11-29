package multi_install;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

import JDBCC.DbConnector;
import factory_funcs.Installments;

public class Multi_installments implements Installments {

	public static void findPendingLoans(String mobile) throws SQLException {
		Connection con = DbConnector.getInstance().getConnection();
		
		PreparedStatement pst=con.prepareStatement("select loan_id,num_installments,installments_paid from multi_installments where mobile=?");
		pst.setString(1, mobile);
		ResultSet table=pst.executeQuery();

			int installments_paid=0;
			int num_installments=0;
			int loan_id=0;
			if(table.next()) {
				installments_paid=table.getInt("installments_paid");
				num_installments=table.getInt("num_installments");
				loan_id=table.getInt("loan_id");
			}
			else {
				System.out.println("No borrower found.");
			}
				
		
			if(installments_paid==num_installments)
				System.out.println("All Installments are paid");
			else {
				pst=con.prepareStatement("update multi_installments set installments_paid=?  where mobile=?");
				pst.setInt(1, installments_paid+1);
				pst.setString(2,mobile);
			
				pst=con.prepareStatement("UPDATE installment SET status=1 WHERE loanid=? AND status=0 ORDER BY loan_date, installment_id LIMIT 1");
				pst.setInt(1, loan_id);
				pst.executeUpdate();
			}
			
		con.close();
		pst.close();
	}
	
	public static void updateExistingLoan() throws SQLException {
		Connection con = DbConnector.getInstance().getConnection();
		 System.out.println("Write the Mobile Number Whose Loan To Update :-");
		 Scanner sc = new Scanner(System.in);
		 String mobile= sc.nextLine();
		 
		 findPendingLoans(mobile);
		 
		 con.close();
		 sc.close();
	}
	
	public static void SaveInstallments(int loan_id,int num_installments) throws SQLException {
		Scanner sc=new Scanner(System.in);
		Connection con = DbConnector.getInstance().getConnection();
		
		for(int i=1;i<=num_installments;i++) {
			System.out.println("----------"+i+" installment ---------");
			
			System.out.println("Enter the Loan Amount :- ");
			int amount=sc.nextInt();
			
			System.out.println("Enter the Due date (YYYY-MM-DD) :- ");
			LocalDate dor = LocalDate.parse(sc.nextLine());
			
			String str="INSERT INTO installment (loanid,loan_date,installment_amt) values (?,?,?)";
			PreparedStatement pst=con.prepareStatement(str);
			
			pst.setInt(1,loan_id);
			pst.setDate(2,java.sql.Date.valueOf(dor));
			pst.setInt(3,amount);
			
			pst.executeUpdate();
		}
		sc.close();
		con.close();
	}
	
	public static void saveLoan(String mobile,int amount_given,int amount_to_return,int interest,int num_installments,String collateral_type,String collateral_info) throws SQLException {
		Connection con = DbConnector.getInstance().getConnection();
		
		String str="INSERT INTO multi_installments (mobile, amt_given, interest, amt_to_be_return,num_installments, collatoral_type, collatoral_information) VALUES (?,?, ?, ?, ?, ?, ?)";
		PreparedStatement pst=con.prepareStatement(str,java.sql.Statement.RETURN_GENERATED_KEYS);
		pst.setString(1,mobile);
		pst.setInt(2,amount_given);
		pst.setInt(3,interest);
		pst.setInt(4,amount_to_return);
		pst.setInt(5, num_installments);
		pst.setString(6,collateral_type);
		pst.setString(7,collateral_info);

		pst.executeUpdate();
		
		
		int loan_id=0;
		ResultSet table=pst.getGeneratedKeys();
        if(table.next()){
        	loan_id=table.getInt(1);
        }
		
        SaveInstallments(loan_id,num_installments);
        
		pst.close();
		con.close();
	}
	
	public void createLoan() throws SQLException {

         Scanner sc=new Scanner(System.in);
         
		 System.out.print("Enter the mobile number:");
		 String mobile = sc.nextLine().trim();
		 
         System.out.print("Enter the amount for loan: ");
         int amount_given =sc.nextInt();
		 sc.nextLine();
		 
		 System.out.print("Enter the Amount To Return: ");
         int amount_to_return =sc.nextInt();
		 sc.nextLine();
         
		 System.out.println("Interest (%): ");
		 int interest = sc.nextInt();
		 
         System.out.print("Number of installments: ");
         int num_installments = sc.nextInt();
         
         System.out.println("Enter the Collatoral Type: ");
		 String collateral_type = sc.next();
		 sc.nextLine();
		 System.out.println("Enter the information for collatoral: ");
		 String collateral_info=sc.nextLine();
		 
		 saveLoan(mobile,amount_given,amount_to_return,interest,num_installments,collateral_type,collateral_info);
		 
		 sc.close();
	}
	
	

}
