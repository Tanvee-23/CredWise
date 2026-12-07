
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

import JDBCC.DbConnector;
import dto.MultiInstallmentDTO;

public class MultiInstallmentDAO {

	public static void SaveInstallments(MultiInstallmentDTO loan, int loan_id, int num_installments)
			throws SQLException {
		Connection con = DbConnector.getInstance().getConnection();

		List<Integer> amounts = loan.getInstallmentAmounts();
		List<java.time.LocalDate> dates = loan.getInstallmentDueDates();

		String str = "INSERT INTO installment (loanid,loan_date,installment_amt) values (?,?,?)";
		PreparedStatement pst = con.prepareStatement(str);

		for (int i = 0; i < num_installments; i++) {
			int amount = amounts.get(i);
			LocalDate dor = dates.get(i);

			pst.setInt(1, loan_id);
			pst.setDate(2, java.sql.Date.valueOf(dor));
			pst.setInt(3, amount);

			pst.executeUpdate();
		}
	}

	public static void saveLoan(MultiInstallmentDTO loan) throws SQLException {

		Connection con = DbConnector.getInstance().getConnection();

		String query = "INSERT INTO multi_installments " + "(mobile, amt_given, interest, amt_to_be_return, "
				+ "num_installments, collatoral_type, collatoral_information) " + "VALUES (?, ?, ?, ?, ?, ?, ?)";

		PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

		pst.setString(1, loan.getMobile());
		pst.setInt(2, loan.getAmountGiven());
		pst.setInt(3, loan.getInterest());
		pst.setInt(4, loan.getAmountToReturn());
		pst.setInt(5, loan.getNumInstallments());
		pst.setString(6, loan.getCollateralType());
		pst.setString(7, loan.getCollateralInfo());

		pst.executeUpdate();

		ResultSet table = pst.getGeneratedKeys();

		if (!table.next()) {
			throw new SQLException("Loan ID was not generated.");
		}

		int loan_id = table.getInt(1);

		SaveInstallments(loan, loan_id, loan.getNumInstallments());
	}

	public static boolean updateExistingLoan(String mobile) throws SQLException {
		Connection con = DbConnector.getInstance().getConnection();

		PreparedStatement pst = con.prepareStatement(
				"select loan_id,num_installments,installments_paid from multi_installments where mobile=?");
		pst.setString(1, mobile);
		ResultSet table = pst.executeQuery();

		int rows = 0;
		
		if (!table.next()) {
            return false;
        }


		int installments_paid = table.getInt("installments_paid");
        int num_installments = table.getInt("num_installments");
        int loan_id = table.getInt("loan_id");
        
        
        if (installments_paid >= num_installments) {
            return false;
        }

				

		pst = con.prepareStatement(
						"UPDATE installment SET status=1 WHERE loanid=? AND status=0 ORDER BY loan_date, installment_id LIMIT 1");
		pst.setInt(1, loan_id);
		rows = pst.executeUpdate();
		if (rows == 0) {
			  return false;
		}
				 
				 
		pst = con.prepareStatement("update multi_installments set installments_paid=?  where loan_id=?");
		pst.setInt(1, installments_paid + 1);
		pst.setInt(2, loan_id);
		pst.executeUpdate();
		return true;
	}
}
