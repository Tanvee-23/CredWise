
package service;

import java.sql.SQLException;
import java.util.List;

import dao.BorrowerDAO;
import dto.BorrowerDTO;

public class BorrowerService {

    public static void saveBorrower(BorrowerDTO borrower) throws SQLException {
        BorrowerDAO.saveBorrower(borrower);
    }

    public static List<BorrowerDTO> getAllBorrowers() throws SQLException {
        return BorrowerDAO.getAllBorrowers();
    }
}
