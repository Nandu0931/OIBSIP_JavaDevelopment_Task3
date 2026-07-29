package ui;

import database.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class IssuedBooksFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public IssuedBooksFrame() {

        setTitle("Issued Books");

        setSize(700, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        model.addColumn("Issue ID");
        model.addColumn("Student");
        model.addColumn("Book ID");
        model.addColumn("Title");
        model.addColumn("Issue Date");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane);

        loadIssuedBooks();

        setVisible(true);
    }

    private void loadIssuedBooks() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM issued_books");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("issue_id") + " | " +
                                rs.getString("student_username") + " | " +
                                rs.getInt("book_id") + " | " +
                                rs.getString("title")
                );

                model.addRow(new Object[]{

                        rs.getInt("issue_id"),
                        rs.getString("student_username"),
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("issue_date")

                });
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}