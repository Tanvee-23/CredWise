package presentation.borrowers;

import java.sql.SQLException;
import java.util.List;

import dto.BorrowerDTO;

public class BorrowerController {

    public static void show_all_borrowers() throws SQLException {

        List<BorrowerDTO> borrowers = service.BorrowerService.getAllBorrowers();

        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-15s %-15s %-20s%n",
                "NAME", "CITY", "DOB", "MOBILE", "OCCUPATION");
        System.out.println("--------------------------------------------------------------------------------");

        for (BorrowerDTO borrower : borrowers) {

            System.out.printf("%-20s %-20s %-15s %-15s %-20s%n",
                    borrower.getName(),
                    borrower.getCity(),
                    borrower.getDob(),
                    borrower.getMobile(),
                    borrower.getOccupation());
        }

        System.out.println("--------------------------------------------------------------------------------");
    }
}