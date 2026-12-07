
package service;

import java.sql.SQLException;

import dao.MultiInstallmentDAO;
import dto.MultiInstallmentDTO;

public class MultiInstallmentService {

    public static void saveLoan(MultiInstallmentDTO loan) throws SQLException {

        MultiInstallmentDAO.saveLoan(loan);
    }

    public static boolean updateExistingLoan(String mobile) throws SQLException {

        return MultiInstallmentDAO.updateExistingLoan(mobile);
    }
}
