import javax.swing.*;
import java.awt.*;
import java.util.Map;
import org.jfree.chart.*;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

public class FinanceTrackerUI extends JFrame {

    private JTextField amountField, dateField;
    private JComboBox<String> categoryBox;
    private JLabel incomeLbl, expenseLbl, balanceLbl;
    private JPanel chartPanel;

    private Account account = new Account();

    public FinanceTrackerUI() {

        setTitle("Personal Finance Tracker");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(createLeftPanel(), BorderLayout.WEST);
        add(createChartPanel(), BorderLayout.CENTER);
        add(createSummaryPanel(), BorderLayout.SOUTH);
    }

    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);

        amountField = new JTextField();
        dateField = new JTextField();
        categoryBox = new JComboBox<>(new String[]{"Salary", "Food", "Rent", "Travel", "Shopping"});

        JButton addIncome = new JButton("➕ Add Income");
        JButton addExpense = new JButton("➖ Add Expense");
        JButton viewReport = new JButton("📄 View Report");

        style(addIncome, new Color(46, 204, 113));
        style(addExpense, new Color(231, 76, 60));
        style(viewReport, new Color(52, 152, 219));

        panel.add(new JLabel("Amount"));
        panel.add(amountField);
        panel.add(new JLabel("Category"));
        panel.add(categoryBox);
        panel.add(new JLabel("Date"));
        panel.add(dateField);
        panel.add(addIncome);
        panel.add(addExpense);
        panel.add(viewReport);

        addIncome.addActionListener(e -> addTransaction(true));
        addExpense.addActionListener(e -> addTransaction(false));
        viewReport.addActionListener(e -> showReport());

        return panel;
    }

    private JPanel createChartPanel() {
        chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBackground(Color.LIGHT_GRAY);
        updateChart();
        return chartPanel;
    }

    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        incomeLbl = new JLabel("Income: ₹0", JLabel.CENTER);
        expenseLbl = new JLabel("Expense: ₹0", JLabel.CENTER);
        balanceLbl = new JLabel("Balance: ₹0", JLabel.CENTER);

        panel.add(incomeLbl);
        panel.add(expenseLbl);
        panel.add(balanceLbl);

        return panel;
    }

    private void addTransaction(boolean isIncome) {
        double amount = Double.parseDouble(amountField.getText());
        String category = categoryBox.getSelectedItem().toString();
        String date = dateField.getText();

        if (isIncome)
            account.addTransaction(new Income(amount, category, date));
        else
            account.addTransaction(new Expense(amount, category, date));

        incomeLbl.setText("Income: ₹" + account.getTotalIncome());
        expenseLbl.setText("Expense: ₹" + account.getTotalExpense());
        balanceLbl.setText("Balance: ₹" + account.getBalance());

        updateChart();
        amountField.setText("");
        dateField.setText("");
    }

    private void updateChart() {
        DefaultPieDataset dataset = new DefaultPieDataset();

        for (Map.Entry<String, Double> e : account.getCategoryTotals().entrySet()) {
            dataset.setValue(e.getKey(), e.getValue());
        }

        JFreeChart chart = ChartFactory.createPieChart(
                "Category-wise Distribution",
                dataset,
                true, true, false
        );

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);

        chartPanel.removeAll();
        chartPanel.add(new ChartPanel(chart), BorderLayout.CENTER);
        chartPanel.revalidate();
    }

    private void showReport() {
        ReportGenerator rg = new ReportGenerator(account);
        JOptionPane.showMessageDialog(this, rg.generateReport(), "Financial Report",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void style(JButton b, Color c) {
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FinanceTrackerUI().setVisible(true));
    }
}
