
package service;

import java.sql.SQLException;
import java.time.temporal.ChronoUnit;

import dao.SingleInstallmentDAO;
import dto.SingleInstallmentDTO;

public class SingleInstallmentService {

    public static void saveLoan(SingleInstallmentDTO loan) throws SQLException {

        int time = (int) ChronoUnit.MONTHS.between(
                loan.getDob(), loan.getDor());

        int amt_to_be_return = calculateTotalPayable(
                loan.getAmtGiven(),
                loan.getInterest(),
                time);

        SingleInstallmentDAO.saveLoan(loan, amt_to_be_return);
    }

    public static int calculateTotalPayable(int amt_given, int interest, int time) {

        int si = (amt_given * interest * time) / (100 * 12);

        int amt_to_be_return = amt_given + si;

        return amt_to_be_return;
    }

    public static boolean updateExistingLoan(String mobile) throws SQLException {

        return SingleInstallmentDAO.updateExistingLoan(mobile);
    }
}
