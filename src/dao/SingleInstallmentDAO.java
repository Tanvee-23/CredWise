
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import JDBCC.DbConnector;
import dto.SingleInstallmentDTO;

public class SingleInstallmentDAO {

    public static void saveLoan(SingleInstallmentDTO loan, int amt_to_be_return) throws SQLException {

        Connection con = DbConnector.getInstance().getConnection();

        String str = "INSERT INTO single_installment "
                + "(mobile, amt_given, dob, dor, interest, amt_to_be_return, collatoral_type, collatoral_information) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pst = con.prepareStatement(str);

        pst.setString(1, loan.getMobile());
        pst.setInt(2, loan.getAmtGiven());
        pst.setDate(3, java.sql.Date.valueOf(loan.getDob()));
        pst.setDate(4, java.sql.Date.valueOf(loan.getDor()));
        pst.setInt(5, loan.getInterest());
        pst.setInt(6, amt_to_be_return);
        pst.setString(7, loan.getCollatoralType());
        pst.setString(8, loan.getCollatoralInformation());

        pst.executeUpdate();

        pst.close();
    }


    public static boolean updateExistingLoan(String mobile) throws SQLException {

        Connection con = DbConnector.getInstance().getConnection();

        String query = "UPDATE single_installment SET status=1 WHERE mobile=?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, mobile);

        int rows = pst.executeUpdate();

        pst.close();

        return rows > 0;
    }
}
