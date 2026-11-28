package borrower_details;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

import JDBCC.DbConnector;

public class Borrower_details {
	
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

	    System.out.println("============================================");

        Connection con=DbConnector.getInstance();
        PreparedStatement pst=con.prepareStatement("insert into borrower_details values(?,?,?,?,?,?,?,?,?,?,?,?)");
        pst.setString(1,name);
        pst.setString(2,address);
        pst.setString(3,city);
        pst.setString(4,alt_contact);
        pst.setDate(5,dob);
        pst.setString(6,mobile);
        pst.setString(7,guarantor_name);
        pst.setString(8,contact);
        pst.setString(9,occupation);
        pst.setString(10,annual_income);
        pst.setString(11,work_add);
        pst.setString(12,info);
        
        pst.executeUpdate();

        System.out.println("Borrower Details Saved Successfully!");
        
        sc.close();
        
        factory_funcs.Type_installment.createInstallment();
	}
	
	public static void show_all_borrowers() throws SQLException {
		
		Connection con=DbConnector.getInstance();
		PreparedStatement pst = con.prepareStatement("select * from borrower_details");
        ResultSet table = pst.executeQuery();
        
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-15s %-15s %-20s%n",
                "NAME", "CITY", "DOB", "MOBILE", "OCCUPATION");
        System.out.println("--------------------------------------------------------------------------------");
        
        
        while (table.next()) {
            String name = table.getString("name");
            String city = table.getString("city");
            String dob = table.getDate("dob").toString();
            String mobile = table.getString("mobile");
            String occupation = table.getString("occupation");
            
            System.out.printf("%-20s %-20s %-15s %-15s %-20s%n",
                    name, city, dob, mobile, occupation);
        }
        
        System.out.println("--------------------------------------------------------------------------------");
        pst.close();
        con.close();
	}
}
