import java.time.LocalDate;

public class Income extends Transaction {
    private final String source;

    public Income(int id, double amount, String description,
                  LocalDate date, String source)
            throws FinanceException {
        super(id, amount, description, date);
        if (source == null || source.trim().isEmpty()) {
            throw new FinanceException(
                "Income source cannot be blank.");
        }
        this.source = source.trim();
    }

    @Override
    public String getType() {
        return "INCOME";
    }

    @Override
    public String getCategoryOrSource() {
        return source;
    }
}
