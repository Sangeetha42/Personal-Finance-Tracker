import java.util.*;

public class Account {

    private double balance = 0;
    private double totalIncome = 0;
    private double totalExpense = 0;
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) {
        balance = t.apply(balance);
        transactions.add(t);

        if (t instanceof Income)
            totalIncome += t.getAmount();
        else
            totalExpense += t.getAmount();
    }

    public double getBalance() {
        return balance;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public double getTotalExpense() {
        return totalExpense;
    }

    public Map<String, Double> getCategoryTotals() {
        Map<String, Double> map = new HashMap<>();
        for (Transaction t : transactions) {
            map.put(
                t.getCategory(),
                map.getOrDefault(t.getCategory(), 0.0) + t.getAmount()
            );
        }
        return map;
    }
}
