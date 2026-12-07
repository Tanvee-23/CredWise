
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import JDBCC.DbConnector;
import dto.BorrowerDTO;

public class BorrowerDAO {

    public static void saveBorrower(BorrowerDTO borrower) throws SQLException {

        Connection con = DbConnector.getInstance().getConnection();

        String query = "INSERT INTO borrower_details VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, borrower.getName());
        pst.setString(2, borrower.getAddress());
        pst.setString(3, borrower.getCity());
        pst.setString(4, borrower.getAltContact());
        pst.setDate(5, borrower.getDob());
        pst.setString(6, borrower.getMobile());
        pst.setString(7, borrower.getGuarantorName());
        pst.setString(8, borrower.getContact());
        pst.setString(9, borrower.getOccupation());
        pst.setString(10, borrower.getAnnualIncome());
        pst.setString(11, borrower.getWorkAdd());
        pst.setString(12, borrower.getInfo());

        pst.executeUpdate();

        pst.close();
    }


    public static List<BorrowerDTO> getAllBorrowers() throws SQLException {

        List<BorrowerDTO> borrowers = new ArrayList<>();

        Connection con = DbConnector.getInstance().getConnection();

        PreparedStatement pst = con.prepareStatement(
                "SELECT * FROM borrower_details");

        ResultSet table = pst.executeQuery();

        while (table.next()) {

            BorrowerDTO borrower = new BorrowerDTO.Builder()
                    .setName(table.getString("name"))
                    .setAddress(table.getString("address"))
                    .setCity(table.getString("city"))
                    .setAltContact(table.getString("alt_contact"))
                    .setDob(table.getDate("dob"))
                    .setMobile(table.getString("mobile"))
                    .setGuarantorName(table.getString("guarantor_name"))
                    .setContact(table.getString("contact"))
                    .setOccupation(table.getString("occupation"))
                    .setAnnualIncome(table.getString("annual_income"))
                    .setWorkAdd(table.getString("work_add"))
                    .setInfo(table.getString("info"))
                    .build();

            borrowers.add(borrower);
        }

        table.close();
        pst.close();

        return borrowers;
    }
}
