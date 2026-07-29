package ui;

import model.Book;
import service.BookService;

import javax.swing.*;
import java.awt.*;

public class DeleteBookFrame extends JFrame {

    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField categoryField;
    private JTextField quantityField;

    private JButton searchButton;
    private JButton deleteButton;
    private JButton clearButton;

    public DeleteBookFrame() {

        setTitle("Delete Book");

        setSize(500,600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setResizable(false);

        JPanel panel = new JPanel(null);

        JLabel heading = new JLabel("DELETE BOOK");

        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));

        heading.setBounds(140,20,250,40);

        panel.add(heading);

        JLabel idLabel = new JLabel("Book ID");

        idLabel.setBounds(40,90,100,30);

        panel.add(idLabel);

        idField = new JTextField();

        idField.setBounds(150,90,170,30);

        panel.add(idField);

        searchButton = new JButton("Search");

        searchButton.setBounds(340,90,100,30);

        panel.add(searchButton);

        JLabel titleLabel = new JLabel("Title");

        titleLabel.setBounds(40,150,100,30);

        panel.add(titleLabel);

        titleField = new JTextField();

        titleField.setEditable(false);

        titleField.setBounds(150,150,290,30);

        panel.add(titleField);

        JLabel authorLabel = new JLabel("Author");

        authorLabel.setBounds(40,210,100,30);

        panel.add(authorLabel);

        authorField = new JTextField();

        authorField.setEditable(false);

        authorField.setBounds(150,210,290,30);

        panel.add(authorField);

        JLabel categoryLabel = new JLabel("Category");

        categoryLabel.setBounds(40,270,100,30);

        panel.add(categoryLabel);

        categoryField = new JTextField();

        categoryField.setEditable(false);

        categoryField.setBounds(150,270,290,30);

        panel.add(categoryField);

        JLabel quantityLabel = new JLabel("Quantity");

        quantityLabel.setBounds(40,330,100,30);

        panel.add(quantityLabel);

        quantityField = new JTextField();

        quantityField.setEditable(false);

        quantityField.setBounds(150,330,290,30);

        panel.add(quantityField);

        deleteButton = new JButton("Delete");

        deleteButton.setBounds(70,430,140,40);

        panel.add(deleteButton);

        clearButton = new JButton("Clear");

        clearButton.setBounds(270,430,140,40);

        panel.add(clearButton);

        add(panel);

        searchButton.addActionListener(e -> searchBook());

        deleteButton.addActionListener(e -> deleteBook());

        clearButton.addActionListener(e -> {

            idField.setText("");
            titleField.setText("");
            authorField.setText("");
            categoryField.setText("");
            quantityField.setText("");

        });

        setVisible(true);

    }
    private void searchBook() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Enter Book ID");
            return;

        }

        try {

            int id = Integer.parseInt(idField.getText().trim());

            BookService service = new BookService();

            Book book = service.getBookById(id);

            if (book == null) {

                JOptionPane.showMessageDialog(this, "Book Not Found");
                return;

            }

            titleField.setText(book.getTitle());
            authorField.setText(book.getAuthor());
            categoryField.setText(book.getCategory());
            quantityField.setText(String.valueOf(book.getQuantity()));

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid Book ID");

        }

    }

    private void deleteBook() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Enter Book ID");
            return;

        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this book?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (option != JOptionPane.YES_OPTION) {

            return;

        }

        try {

            int id = Integer.parseInt(idField.getText().trim());

            BookService service = new BookService();

            boolean success = service.deleteBook(id);

            if (success) {

                JOptionPane.showMessageDialog(this, "Book Deleted Successfully!");

                dispose();

            } else {

                JOptionPane.showMessageDialog(this, "Book ID Not Found!");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid Book ID");

        }

    }

}
