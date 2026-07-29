package ui;

import model.Book;
import service.BookService;

import javax.swing.*;
import java.awt.*;

public class AddBookFrame extends JFrame {

    private JTextField titleField;
    private JTextField authorField;
    private JTextField categoryField;
    private JTextField quantityField;

    public AddBookFrame() {

        setTitle("Add Book");
        setSize(500,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(null);

        JLabel title = new JLabel("ADD NEW BOOK");
        title.setFont(new Font("Segoe UI",Font.BOLD,22));
        title.setBounds(130,20,250,35);

        JLabel l1 = new JLabel("Title");
        l1.setBounds(50,90,100,30);

        titleField = new JTextField();
        titleField.setBounds(180,90,230,30);

        JLabel l2 = new JLabel("Author");
        l2.setBounds(50,140,100,30);

        authorField = new JTextField();
        authorField.setBounds(180,140,230,30);

        JLabel l3 = new JLabel("Category");
        l3.setBounds(50,190,100,30);

        categoryField = new JTextField();
        categoryField.setBounds(180,190,230,30);

        JLabel l4 = new JLabel("Quantity");
        l4.setBounds(50,240,100,30);

        quantityField = new JTextField();
        quantityField.setBounds(180,240,230,30);

        JButton save = new JButton("Save Book");
        save.setBounds(150,330,180,40);

        panel.add(title);

        panel.add(l1);
        panel.add(titleField);

        panel.add(l2);
        panel.add(authorField);

        panel.add(l3);
        panel.add(categoryField);

        panel.add(l4);
        panel.add(quantityField);

        panel.add(save);

        add(panel);

        save.addActionListener(e -> saveBook());

        setVisible(true);

    }

    private void saveBook() {

        if(titleField.getText().trim().isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Title");
            return;
        }

        if(authorField.getText().trim().isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Author");
            return;
        }

        if(categoryField.getText().trim().isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Category");
            return;
        }

        if(quantityField.getText().trim().isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Quantity");
            return;
        }

        try{

            Book book = new Book();

            book.setTitle(titleField.getText().trim());
            book.setAuthor(authorField.getText().trim());
            book.setCategory(categoryField.getText().trim());
            book.setQuantity(Integer.parseInt(quantityField.getText().trim()));

            BookService service = new BookService();

            boolean success = service.addBook(book);

            if(success){

                JOptionPane.showMessageDialog(this,"Book Added Successfully!");

                dispose();

            }else{

                JOptionPane.showMessageDialog(this,"Unable to Add Book!");

            }

        }catch(Exception ex){

            JOptionPane.showMessageDialog(this,"Quantity must be a number.");

        }

    }

}