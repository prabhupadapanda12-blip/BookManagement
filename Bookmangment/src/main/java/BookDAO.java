import java.sql.*;

public class BookDAO {

    // Insert Book
    public void addBook(Book book) {

        String sql =
            "INSERT INTO books(title,author,price) VALUES(?,?,?)";

        try (Connection con =
                DBConnection.getConnection();

             PreparedStatement pst =
                con.prepareStatement(sql)) {

            pst.setString(1, book.getTitle());
            pst.setString(2, book.getAuthor());
            pst.setDouble(3, book.getPrice());

            pst.executeUpdate();

            System.out.println("Book Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Books
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try (Connection con =
                DBConnection.getConnection();

             Statement st =
                con.createStatement();

             ResultSet rs =
                st.executeQuery(sql)) {

            while(rs.next()) {

                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("title") + " " +
                    rs.getString("author") + " " +
                    rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Book
    public void deleteBook(int id) {

        String sql =
            "DELETE FROM books WHERE id=?";

        try (Connection con =
                DBConnection.getConnection();

             PreparedStatement pst =
                con.prepareStatement(sql)) {

            pst.setInt(1, id);

            pst.executeUpdate();

            System.out.println("Book Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}