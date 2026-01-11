import java.util.Map;

public class ReportGenerator {

    private Account account;

    public ReportGenerator(Account account) {
        this.account = account;
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();

        sb.append("PERSONAL FINANCE REPORT\n");
        sb.append("------------------------------\n");
        sb.append("Total Income  : ₹").append(account.getTotalIncome()).append("\n");
        sb.append("Total Expense : ₹").append(account.getTotalExpense()).append("\n");
        sb.append("Balance       : ₹").append(account.getBalance()).append("\n\n");

        sb.append("CATEGORY-WISE SUMMARY\n");
        sb.append("------------------------------\n");

        for (Map.Entry<String, Double> e : account.getCategoryTotals().entrySet()) {
            sb.append(e.getKey()).append(" : ₹").append(e.getValue()).append("\n");
        }

        return sb.toString();
    }
}
