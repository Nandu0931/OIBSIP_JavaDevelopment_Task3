package ui;

import service.LoginService;
import session.UserSession;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton studentLoginButton;
    private JButton adminLoginButton;

    public LoginFrame() {

        setTitle("Digital Library Management System");
        setSize(550,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245,248,255));

        JLabel title = new JLabel("DIGITAL LIBRARY MANAGEMENT SYSTEM");
        title.setBounds(25,30,500,40);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,22));
        title.setForeground(new Color(33,57,105));

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(70,120,100,25);
        userLabel.setFont(new Font("Segoe UI",Font.BOLD,15));

        usernameField = new JTextField();
        usernameField.setBounds(180,120,260,35);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(70,185,100,25);
        passLabel.setFont(new Font("Segoe UI",Font.BOLD,15));

        passwordField = new JPasswordField();
        passwordField.setBounds(180,185,260,35);

        studentLoginButton = new JButton("Student Login");
        studentLoginButton.setBounds(70,290,170,45);

        adminLoginButton = new JButton("Admin Login");
        adminLoginButton.setBounds(270,290,170,45);

        panel.add(title);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(studentLoginButton);
        panel.add(adminLoginButton);

        add(panel);

        studentLoginButton.addActionListener(e -> studentLogin());

        adminLoginButton.addActionListener(e -> {

            dispose();
            new AdminLoginFrame();

        });

        setVisible(true);
    }

    private void studentLogin(){

        String username=usernameField.getText().trim();
        String password=new String(passwordField.getPassword()).trim();

        if(username.isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Username");
            return;
        }

        if(password.isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Password");
            return;
        }

        LoginService service=new LoginService();

        boolean valid=service.validateLogin(username,password);

        if(valid){

            UserSession.setUsername(username);

            JOptionPane.showMessageDialog(this,"Student Login Successful");

            dispose();

            new StudentDashboardFrame();

        }else{

            JOptionPane.showMessageDialog(this,"Invalid Username or Password");

        }

    }

}