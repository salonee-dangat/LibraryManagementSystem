package operations;

import connection.MySqlConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DisplayOperation {

    public void displayBooks() {

        try {

            Connection con = MySqlConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM Books");

            System.out.println("\n================ BOOKS ================");

            while (rs.next()) {

                System.out.println(
                        "Book ID      : " + rs.getInt("book_id"));
                System.out.println(
                        "Book Name    : " + rs.getString("book_name"));
                System.out.println(
                        "Author       : " + rs.getString("author_name"));
                System.out.println(
                        "Publisher    : " + rs.getString("publisher"));
                System.out.println(
                        "Price        : " + rs.getDouble("price"));
                System.out.println(
                        "Quantity     : " + rs.getInt("quantity"));
                System.out.println("--------------------------------------");

            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    public void displayMembers() {

        try {

            Connection con = MySqlConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM Members");

            System.out.println("\n=============== MEMBERS ===============");

            while (rs.next()) {

                System.out.println(
                        "Member ID : " + rs.getInt("member_id"));
                System.out.println(
                        "Name      : " + rs.getString("member_name"));
                System.out.println(
                        "Email     : " + rs.getString("email"));
                System.out.println(
                        "Phone     : " + rs.getString("phone"));
                System.out.println("--------------------------------------");

            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    public void displayIssueRecords() {

        try {

            Connection con = MySqlConnection.getConnection();

            Statement st = con.createStatement();

            String sql =
                    "SELECT issue_id, member_id, book_id, issue_date, return_date FROM IssueBook";

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n============= ISSUE RECORDS =============");

            while (rs.next()) {

                System.out.println(
                        "Issue ID    : " + rs.getInt("issue_id"));
                System.out.println(
                        "Member ID   : " + rs.getInt("member_id"));
                System.out.println(
                        "Book ID     : " + rs.getInt("book_id"));
                System.out.println(
                        "Issue Date  : " + rs.getDate("issue_date"));
                System.out.println(
                        "Return Date : " + rs.getDate("return_date"));
                System.out.println("-----------------------------------------");

            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

}