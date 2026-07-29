package ui;

import session.UserSession;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {

    public AdminDashboardFrame() {

        setTitle("Admin Dashboard");
        setSize(800,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245,248,255));

        JLabel title = new JLabel("LIBRARY ADMIN DASHBOARD");
        title.setFont(new Font("Segoe UI",Font.BOLD,24));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(120,25,520,40);

        JLabel welcome = new JLabel("Welcome : " + UserSession.getUsername());
        welcome.setBounds(30,80,250,30);
        welcome.setFont(new Font("Segoe UI",Font.BOLD,16));

        JButton addBook = new JButton("Add Book");
        JButton viewBook = new JButton("View Books");
        JButton searchBook = new JButton("Search Book");
        JButton updateBook = new JButton("Update Book");
        JButton deleteBook = new JButton("Delete Book");
        JButton issuedBooks = new JButton("Issued Books");
        JButton logout = new JButton("Logout");

        addBook.setBounds(80,150,250,50);
        viewBook.setBounds(450,150,250,50);

        searchBook.setBounds(80,240,250,50);
        updateBook.setBounds(450,240,250,50);

        deleteBook.setBounds(80,330,250,50);
        issuedBooks.setBounds(450,330,250,50);

        logout.setBounds(270,450,250,50);

        panel.add(title);
        panel.add(welcome);

        panel.add(addBook);
        panel.add(viewBook);

        panel.add(searchBook);
        panel.add(updateBook);

        panel.add(deleteBook);
        panel.add(issuedBooks);

        panel.add(logout);

        add(panel);

        logout.addActionListener(e->{

            UserSession.clearSession();

            dispose();

            new LoginFrame();

        });

        addBook.addActionListener(e->new AddBookFrame());

        viewBook.addActionListener(e->new ViewBooksFrame());

        searchBook.addActionListener(e->new SearchBookFrame());

        updateBook.addActionListener(e->new UpdateBookFrame());

        deleteBook.addActionListener(e->new DeleteBookFrame());

        issuedBooks.addActionListener(e->new IssuedBooksFrame());

        setVisible(true);

    }

}