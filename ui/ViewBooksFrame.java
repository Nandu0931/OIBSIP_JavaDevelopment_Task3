package ui;

import model.Book;
import service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ViewBooksFrame extends JFrame {

    JTable table;

    public ViewBooksFrame() {

        setTitle("View Books");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {
                "Book ID",
                "Title",
                "Author",
                "Category",
                "Quantity"
        };

        DefaultTableModel model = new DefaultTableModel(columns,0);

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);

        add(pane, BorderLayout.CENTER);

        BookService service = new BookService();

        ArrayList<Book> books = service.getAllBooks();

        for(Book b : books){

            model.addRow(new Object[]{

                    b.getBookId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    b.getQuantity()

            });

        }

        setVisible(true);

    }

}