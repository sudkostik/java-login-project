
package app;

import javax.swing.*;


import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class LoginForm extends JFrame {

    private static final long serialVersionUID = 1L;
	private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginForm() {
        setTitle("Giriş Yap");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        
        add(new JLabel("Kullanıcı Adı:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Şifre:"));
        passwordField = new JPasswordField();
        add(passwordField);

        loginButton = new JButton("Giriş Yap");
        add(loginButton);

        
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loginUser();
            }
        });

        setVisible(true);
    }

    private void loginUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Giriş başarılı, hoş geldin " + username + "!");
            } else {
                JOptionPane.showMessageDialog(this, "Kullanıcı adı veya şifre hatalı.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
