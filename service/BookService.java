package service;

import database.DBConnection;
import model.Book;

import java.sql.*;
import java.util.ArrayList;

public class BookService {

    // Add Book
    public boolean addBook(Book book) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO books(title,author,category,quantity) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }
    // View Books
    public ArrayList<Book> getAllBooks() {

        ArrayList<Book> books = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM books");

            while (rs.next()) {

                Book b = new Book();

                b.setBookId(rs.getInt("book_id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setCategory(rs.getString("category"));
                b.setQuantity(rs.getInt("quantity"));

                books.add(b);

            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return books;
    }

    // Search Book
    public ArrayList<Book> searchBook(String keyword) {

        ArrayList<Book> books = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books WHERE title LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Book b = new Book();

                b.setBookId(rs.getInt("book_id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setCategory(rs.getString("category"));
                b.setQuantity(rs.getInt("quantity"));

                books.add(b);

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return books;
    }
    // Get Book By ID
    public Book getBookById(int id) {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet test = st.executeQuery("SELECT book_id, title FROM books");

            System.out.println("===== BOOKS IN DATABASE =====");

            while (test.next()) {

                System.out.println(
                        test.getInt("book_id") + " - " +
                                test.getString("title"));

            }

            System.out.println("=============================");

            String sql = "SELECT * FROM books WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Book book = new Book();

                book.setBookId(rs.getInt("book_id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setCategory(rs.getString("category"));
                book.setQuantity(rs.getInt("quantity"));

                rs.close();
                ps.close();
                con.close();

                return book;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;
    }

    // Update Book
    public boolean updateBook(Book book) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE books SET title=?, author=?, category=?, quantity=? WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());
            ps.setInt(5, book.getBookId());

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    // Delete Book
    public boolean deleteBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM books WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    // Issue Book
    public boolean issueBook(String studentUsername,
                             int bookId,
                             String title,
                             String issueDate) {

        try {

            Connection con = DBConnection.getConnection();

            con.setAutoCommit(false);

            // Check book quantity
            String checkSql = "SELECT quantity FROM books WHERE book_id=?";

            PreparedStatement checkPs = con.prepareStatement(checkSql);

            checkPs.setInt(1, bookId);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {

                rs.close();
                checkPs.close();
                con.close();

                return false;

            }

            int quantity = rs.getInt("quantity");

            rs.close();
            checkPs.close();

            if (quantity <= 0) {

                con.close();

                return false;

            }

            // Insert issued book
            String issueSql =
                    "INSERT INTO issued_books(student_username,book_id,title,issue_date) VALUES(?,?,?,?)";

            PreparedStatement issuePs = con.prepareStatement(issueSql);

            issuePs.setString(1, studentUsername);
            issuePs.setInt(2, bookId);
            issuePs.setString(3, title);
            issuePs.setDate(4, java.sql.Date.valueOf(issueDate));

            int issueRows = issuePs.executeUpdate();

            // Reduce quantity
            String updateSql =
                    "UPDATE books SET quantity = quantity - 1 WHERE book_id=?";

            PreparedStatement updatePs = con.prepareStatement(updateSql);

            updatePs.setInt(1, bookId);

            int updateRows = updatePs.executeUpdate();

            if (issueRows > 0 && updateRows > 0) {

                con.commit();

                issuePs.close();
                updatePs.close();
                con.close();

                return true;

            }

            con.rollback();

            issuePs.close();
            updatePs.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    // Return Book
    public boolean returnBook(String studentUsername, int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            con.setAutoCommit(false);

            // Check whether the student has issued this book
            String checkSql =
                    "SELECT * FROM issued_books WHERE student_username=? AND book_id=?";

            PreparedStatement checkPs = con.prepareStatement(checkSql);

            checkPs.setString(1, studentUsername);
            checkPs.setInt(2, bookId);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {

                rs.close();
                checkPs.close();
                con.close();

                return false;

            }

            rs.close();
            checkPs.close();

            // Delete from issued_books
            String deleteSql =
                    "DELETE FROM issued_books WHERE student_username=? AND book_id=?";

            PreparedStatement deletePs = con.prepareStatement(deleteSql);

            deletePs.setString(1, studentUsername);
            deletePs.setInt(2, bookId);

            int deleteRows = deletePs.executeUpdate();

            // Increase quantity
            String updateSql =
                    "UPDATE books SET quantity = quantity + 1 WHERE book_id=?";

            PreparedStatement updatePs = con.prepareStatement(updateSql);

            updatePs.setInt(1, bookId);

            int updateRows = updatePs.executeUpdate();

            if (deleteRows > 0 && updateRows > 0) {

                con.commit();

                deletePs.close();
                updatePs.close();
                con.close();

                return true;

            }

            con.rollback();

            deletePs.close();
            updatePs.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

}