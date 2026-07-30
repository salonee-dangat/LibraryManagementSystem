package operations;

import connection.MySqlConnection;
import model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookOperation {

    public void addBook(Book book) {

        try {

            Connection con = MySqlConnection.getConnection();

            String sql = "INSERT INTO Books(book_name, author_name, publisher, price, quantity) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getBookName());
            ps.setString(2, book.getAuthorName());
            ps.setString(3, book.getPublisher());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, book.getQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Added Successfully.");
            } else {
                System.out.println("Book could not be added.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

}