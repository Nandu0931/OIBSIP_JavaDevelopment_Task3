package ui;

import model.Book;
import service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class SearchBookFrame extends JFrame {

    JTextField searchField;
    JTable table;
    DefaultTableModel model;

    public SearchBookFrame() {

        setTitle("Search Book");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel top=new JPanel();

        JLabel lbl=new JLabel("Book Title");

        searchField=new JTextField(25);

        JButton search=new JButton("Search");

        top.add(lbl);
        top.add(searchField);
        top.add(search);

        add(top,BorderLayout.NORTH);

        String columns[]={
                "Book ID",
                "Title",
                "Author",
                "Category",
                "Quantity"
        };

        model=new DefaultTableModel(columns,0);

        table=new JTable(model);

        add(new JScrollPane(table),BorderLayout.CENTER);

        search.addActionListener(e->searchBook());

        setVisible(true);

    }

    private void searchBook(){

        model.setRowCount(0);

        BookService service=new BookService();

        ArrayList<Book> books=service.searchBook(searchField.getText().trim());

        for(Book b:books){

            model.addRow(new Object[]{

                    b.getBookId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    b.getQuantity()

            });

        }

        if(books.isEmpty()){

            JOptionPane.showMessageDialog(this,"No Book Found");

        }

    }

}