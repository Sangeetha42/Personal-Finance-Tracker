public class Income extends Transaction {

    public Income(double amount, String category, String date) {
        super(amount, category, date);
    }

    @Override
    public double apply(double balance) {
        return balance + amount;
    }
}
