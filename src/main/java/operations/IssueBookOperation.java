package operations;

import connection.MySqlConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class IssueBookOperation {

    public void issueBook(int bookId, int memberId) {

        try {

            Connection con = MySqlConnection.getConnection();

            String sql = "INSERT INTO IssueBook(member_id,book_id,issue_date,return_date) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            LocalDate issueDate = LocalDate.now();
            LocalDate returnDate = issueDate.plusDays(7);

            ps.setInt(1, memberId);
            ps.setInt(2, bookId);
            ps.setDate(3, java.sql.Date.valueOf(issueDate));
            ps.setDate(4, java.sql.Date.valueOf(returnDate));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Issued Successfully.");
            } else {
                System.out.println("Issue Failed.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

}