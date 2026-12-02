import java.time.LocalDate;

public class Expense extends Transaction {
    private final String category;

    public Expense(int id, double amount, String description,
                   LocalDate date, String category)
            throws FinanceException {
        super(id, amount, description, date);
        if (category == null || category.trim().isEmpty()) {
            throw new FinanceException(
                "Expense category cannot be blank.");
        }
        this.category = category.trim();
    }

    @Override
    public String getType() {
        return "EXPENSE";
    }

    @Override
    public String getCategoryOrSource() {
        return category;
    }
}
