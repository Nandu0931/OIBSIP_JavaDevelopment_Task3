package ui;

import service.AdminLoginService;
import session.UserSession;

import javax.swing.*;
import java.awt.*;

public class AdminLoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton loginButton;
    private JButton backButton;

    public AdminLoginFrame() {

        setTitle("Admin Login");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245,248,255));

        JLabel title = new JLabel("ADMIN LOGIN");
        title.setFont(new Font("Segoe UI",Font.BOLD,24));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(80,30,320,40);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(60,110,100,30);

        usernameField = new JTextField();
        usernameField.setBounds(170,110,230,35);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(60,170,100,30);

        passwordField = new JPasswordField();
        passwordField.setBounds(170,170,230,35);

        loginButton = new JButton("Login");
        loginButton.setBounds(80,270,130,40);

        backButton = new JButton("Back");
        backButton.setBounds(260,270,130,40);

        panel.add(title);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(backButton);

        add(panel);

        loginButton.addActionListener(e -> adminLogin());

        backButton.addActionListener(e -> {

            dispose();
            new LoginFrame();

        });

        setVisible(true);
    }

    private void adminLogin() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if(username.isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Username");
            return;
        }

        if(password.isEmpty()){

            JOptionPane.showMessageDialog(this,"Enter Password");
            return;
        }

        AdminLoginService service = new AdminLoginService();

        boolean valid = service.validateAdminLogin(username,password);

        if(valid){

            UserSession.setUsername(username);

            JOptionPane.showMessageDialog(this,"Admin Login Successful");

            dispose();

            new AdminDashboardFrame();

        }else{

            JOptionPane.showMessageDialog(this,"Invalid Username or Password");

        }

    }

}