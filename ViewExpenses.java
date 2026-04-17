import javax.swing.*;
import java.sql.*;

public class ViewExpenses extends JFrame {
    JTextArea area;
    int userId;

    public ViewExpenses(int userId) {
        this.userId = userId;

        setTitle("Expenses");
        setSize(400, 300);

        area = new JTextArea();
        add(new JScrollPane(area));

        loadData();

        setVisible(true);
    }

    void loadData() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM transactions WHERE user_id=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                area.append(
                    rs.getString("date") + " | " +
                    rs.getDouble("amount") + " | " +
                    rs.getString("category") + "\n"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}