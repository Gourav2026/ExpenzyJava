import java.time.YearMonth;
import java.util.*;

public class FinanceManager {
    private final List<Transaction> transactions =
        new ArrayList<>();
    private final FileManager fileManager;

    public FinanceManager(FileManager fileManager) {
        this.fileManager = fileManager;
        transactions.addAll(fileManager.loadTransactions());
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        fileManager.saveTransactions(transactions);
    }

    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Income) total += t.getAmount();
        }
        return total;
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Expense) total += t.getAmount();
        }
        return total;
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpenses();
    }

    public Map<String, Double> categoryTotals() {
        Map<String, Double> totals = new TreeMap<>();
        for (Transaction t : transactions) {
            if (t instanceof Expense) {
                String category = t.getCategoryOrSource();
                totals.put(category,
                    totals.getOrDefault(category, 0.0)
                    + t.getAmount());
            }
        }
        return totals;
    }

    public double expensesForMonth(YearMonth month) {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Expense &&
                YearMonth.from(t.getDate()).equals(month)) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public int nextId() {
        int max = 0;
        for (Transaction t : transactions) {
            if (t.getId() > max) max = t.getId();
        }
        return max + 1;
    }
}
