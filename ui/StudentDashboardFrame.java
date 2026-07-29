package ui;

import session.UserSession;

import javax.swing.*;
import java.awt.*;

public class StudentDashboardFrame extends JFrame {

    public StudentDashboardFrame() {

        setTitle("Student Dashboard");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Welcome, " + UserSession.getUsername());
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(180,40,350,40);

        JButton searchBook = new JButton("Search Book");
        searchBook.setBounds(220,120,220,45);

        JButton issueBook = new JButton("Issue Book");
        issueBook.setBounds(220,190,220,45);

        JButton returnBook = new JButton("Return Book");
        returnBook.setBounds(220,260,220,45);

        JButton logout = new JButton("Logout");
        logout.setBounds(220,330,220,45);

        // Search Book
        searchBook.addActionListener(e -> new SearchBookFrame());

        // Issue Book
        issueBook.addActionListener(e -> new IssueBookFrame());

        // Return Book
        returnBook.addActionListener(e -> new ReturnBookFrame());

        // Logout
        logout.addActionListener(e -> {

            UserSession.clearSession();

            dispose();

            new LoginFrame();

        });

        panel.add(title);
        panel.add(searchBook);
        panel.add(issueBook);
        panel.add(returnBook);
        panel.add(logout);

        add(panel);

        setVisible(true);

    }

}