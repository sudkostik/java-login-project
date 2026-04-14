package app;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import app.Database;


public class RegisterForm extends JFrame {

    private static final long serialVersionUID = 1L;
	private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;

    public RegisterForm() {
        setTitle("Kayıt Ol");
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

        registerButton = new JButton("Kayıt Ol");
        add(registerButton);


        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });

        setVisible(true);
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun.");
            return;
        }

        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Kayıt başarılı!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Kayıt başarısız: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Database.createNewTable(); 
        new RegisterForm(); 
    }
    }
	


