package operations;

import connection.MySqlConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ReturnBookOperation {

    public void returnBook(int issueId) {

        try {

            Connection con = MySqlConnection.getConnection();

            String sql = "DELETE FROM IssueBook WHERE issue_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, issueId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Book Returned Successfully.");

            } else {

                System.out.println("Issue ID Not Found.");

            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

}