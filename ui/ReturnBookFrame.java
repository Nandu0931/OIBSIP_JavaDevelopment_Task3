package ui;

import service.BookService;
import session.UserSession;

import javax.swing.*;
import java.awt.*;

public class ReturnBookFrame extends JFrame {

    private JTextField studentField;
    private JTextField bookIdField;

    private JButton returnButton;
    private JButton clearButton;

    public ReturnBookFrame() {

        setTitle("Return Book");
        setSize(450,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(null);

        JLabel heading = new JLabel("RETURN BOOK");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(120,20,250,35);
        panel.add(heading);

        JLabel studentLabel = new JLabel("Student");
        studentLabel.setBounds(40,90,100,30);
        panel.add(studentLabel);

        studentField = new JTextField();
        studentField.setBounds(150,90,220,30);
        studentField.setEditable(false);
        studentField.setText(UserSession.getUsername());
        panel.add(studentField);

        JLabel idLabel = new JLabel("Book ID");
        idLabel.setBounds(40,150,100,30);
        panel.add(idLabel);

        bookIdField = new JTextField();
        bookIdField.setBounds(150,150,220,30);
        panel.add(bookIdField);

        returnButton = new JButton("Return");
        returnButton.setBounds(60,230,120,40);
        panel.add(returnButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(230,230,120,40);
        panel.add(clearButton);

        add(panel);

        returnButton.addActionListener(e -> returnBook());

        clearButton.addActionListener(e -> bookIdField.setText(""));

        setVisible(true);
    }

    private void returnBook() {

        if (bookIdField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Enter Book ID");
            return;

        }

        try {

            int bookId = Integer.parseInt(bookIdField.getText().trim());

            BookService service = new BookService();

            boolean success = service.returnBook(
                    studentField.getText(),
                    bookId
            );

            if (success) {

                JOptionPane.showMessageDialog(this,
                        "Book Returned Successfully!");

                bookIdField.setText("");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Return Failed!");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Book ID");

        }
    }
}