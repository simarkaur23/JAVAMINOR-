import javax.swing.*;

public class Dashboard extends JFrame {
    int userId;

    public Dashboard(int userId) {
        this.userId = userId;

        setTitle("Dashboard");
        setSize(400, 300);
        setLayout(null);

        JButton addBtn = new JButton("Add Expense");
        addBtn.setBounds(100, 50, 200, 40);
        add(addBtn);

        JButton viewBtn = new JButton("View Expenses");
        viewBtn.setBounds(100, 120, 200, 40);
        add(viewBtn);

        addBtn.addActionListener(e -> new AddExpense(userId));
        viewBtn.addActionListener(e -> new ViewExpenses(userId));

        setVisible(true);
    }
}