import java.time.LocalDate;

public abstract class Transaction {
    private final int id;
    private final double amount;
    private final String description;
    private final LocalDate date;

    public Transaction(int id, double amount,
                       String description, LocalDate date)
            throws FinanceException {
        if (amount <= 0) {
            throw new FinanceException(
                "Amount must be greater than zero.");
        }
        if (description == null ||
            description.trim().isEmpty()) {
            throw new FinanceException(
                "Description cannot be blank.");
        }
        if (date == null) {
            throw new FinanceException("Date is required.");
        }

        this.id = id;
        this.amount = amount;
        this.description = description.trim();
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public abstract String getType();
    public abstract String getCategoryOrSource();

    public String toFileString() {
        return getType() + "," + id + "," + amount + ","
            + description.replace(",", " ") + ","
            + date + "," + getCategoryOrSource()
                .replace(",", " ");
    }
}
