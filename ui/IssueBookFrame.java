package ui;

import model.Book;
import service.BookService;
import session.UserSession;

import javax.swing.*;
import java.awt.*;

public class IssueBookFrame extends JFrame {

    private JTextField studentField;
    private JTextField bookIdField;
    private JTextField titleField;
    private JTextField issueDateField;

    private JButton searchButton;
    private JButton issueButton;
    private JButton clearButton;

    public IssueBookFrame() {

        setTitle("Issue Book");

        setSize(500, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setResizable(false);

        JPanel panel = new JPanel(null);

        JLabel heading = new JLabel("ISSUE BOOK");

        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));

        heading.setBounds(150,20,200,40);

        panel.add(heading);

        JLabel studentLabel = new JLabel("Student");

        studentLabel.setBounds(40,90,100,30);

        panel.add(studentLabel);

        studentField = new JTextField();

        studentField.setBounds(150,90,250,30);

        studentField.setEditable(false);

        studentField.setText(UserSession.getUsername());

        panel.add(studentField);

        JLabel idLabel = new JLabel("Book ID");

        idLabel.setBounds(40,140,100,30);

        panel.add(idLabel);

        bookIdField = new JTextField();

        bookIdField.setBounds(150,140,150,30);

        panel.add(bookIdField);

        searchButton = new JButton("Search");

        searchButton.setBounds(320,140,100,30);

        panel.add(searchButton);

        JLabel titleLabel = new JLabel("Title");

        titleLabel.setBounds(40,200,100,30);

        panel.add(titleLabel);

        titleField = new JTextField();

        titleField.setBounds(150,200,250,30);

        titleField.setEditable(false);

        panel.add(titleField);

        JLabel dateLabel = new JLabel("Issue Date");

        dateLabel.setBounds(40,260,100,30);

        panel.add(dateLabel);

        issueDateField = new JTextField();

        issueDateField.setBounds(150,260,250,30);

        issueDateField.setText(java.time.LocalDate.now().toString());

        panel.add(issueDateField);

        issueButton = new JButton("Issue");

        issueButton.setBounds(70,350,130,40);

        panel.add(issueButton);

        clearButton = new JButton("Clear");

        clearButton.setBounds(250,350,130,40);

        panel.add(clearButton);

        add(panel);

        searchButton.addActionListener(e -> searchBook());

        issueButton.addActionListener(e -> issueBook());

        clearButton.addActionListener(e -> {

            bookIdField.setText("");
            titleField.setText("");

        });

        setVisible(true);

    }
    private void searchBook() {

        if (bookIdField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Enter Book ID");
            return;

        }

        try {

            int id = Integer.parseInt(bookIdField.getText().trim());

            BookService service = new BookService();

            Book book = service.getBookById(id);

            if (book == null) {

                JOptionPane.showMessageDialog(this, "Book Not Found");
                return;

            }

            if (book.getQuantity() <= 0) {

                JOptionPane.showMessageDialog(this, "Book Out Of Stock");
                return;

            }

            titleField.setText(book.getTitle());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid Book ID");

        }

    }

    private void issueBook() {

        if (bookIdField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Enter Book ID");
            return;

        }

        try {

            int id = Integer.parseInt(bookIdField.getText().trim());

            String student = studentField.getText();

            String title = titleField.getText();

            String issueDate = issueDateField.getText();

            BookService service = new BookService();

            boolean success = service.issueBook(student, id, title, issueDate);

            System.out.println("Student = " + student);
            System.out.println("Book ID = " + id);
            System.out.println("Title = " + title);
            System.out.println("Date = " + issueDate);
            System.out.println("Success = " + success);

            if (success) {

                JOptionPane.showMessageDialog(this,
                        "Book Issued Successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Unable To Issue Book!");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

        }

    }

}