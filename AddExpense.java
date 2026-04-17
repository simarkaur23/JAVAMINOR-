import javax.swing.*;
import java.sql.*;

public class AddExpense extends JFrame {
    JTextField amountField, categoryField, noteField;
    JButton saveBtn;
    int userId;

    public AddExpense(int userId) {
        this.userId = userId;

        setTitle("Add Expense");
        setSize(300, 300);
        setLayout(null);

        amountField = new JTextField();
        amountField.setBounds(100, 30, 150, 25);
        add(new JLabel("Amount")).setBounds(30, 30, 80, 25);
        add(amountField);

        categoryField = new JTextField();
        categoryField.setBounds(100, 70, 150, 25);
        add(new JLabel("Category")).setBounds(30, 70, 80, 25);
        add(categoryField);

        noteField = new JTextField();
        noteField.setBounds(100, 110, 150, 25);
        add(new JLabel("Note")).setBounds(30, 110, 80, 25);
        add(noteField);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(100, 160, 100, 30);
        add(saveBtn);

        saveBtn.addActionListener(e -> saveExpense());

        setVisible(true);
    }

    void saveExpense() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO transactions(user_id, amount, category, type, date, note) VALUES(?,?,?,?,CURDATE(),?)";

            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, userId);
            pst.setDouble(2, Double.parseDouble(amountField.getText()));
            pst.setString(3, categoryField.getText());
            pst.setString(4, "expense");
            pst.setString(5, noteField.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Expense Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}