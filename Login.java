import javax.swing.*;
import java.sql.*;

public class Login extends JFrame {
    JTextField emailField;
    JPasswordField passField;
    JButton loginBtn;

    public Login() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);

        JLabel email = new JLabel("Email:");
        email.setBounds(30, 30, 80, 25);
        add(email);

        emailField = new JTextField();
        emailField.setBounds(100, 30, 150, 25);
        add(emailField);

        JLabel pass = new JLabel("Password:");
        pass.setBounds(30, 70, 80, 25);
        add(pass);

        passField = new JPasswordField();
        passField.setBounds(100, 70, 150, 25);
        add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 110, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> loginUser());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void loginUser() {
        try {
            // 👇 YE LINE PEHLE SE HOTI HAI
            Connection conn = DBConnection.getConnection();

            // 👇 YAHI ADD KARNA HAI (IMPORTANT)
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Database not connected!");
                return;
            }

            // 👇 QUERY WAALI LINE
            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, emailField.getText());
            pst.setString(2, new String(passField.getPassword()));

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                new Dashboard(rs.getInt("id"));
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
