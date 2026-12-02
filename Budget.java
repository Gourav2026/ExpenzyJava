import java.time.YearMonth;

public class Budget {
    private final YearMonth month;
    private final double limit;

    public Budget(YearMonth month, double limit)
            throws FinanceException {
        if (month == null || limit <= 0) {
            throw new FinanceException(
                "A month and positive budget are required.");
        }
        this.month = month;
        this.limit = limit;
    }

    public YearMonth getMonth() {
        return month;
    }

    public double getLimit() {
        return limit;
    }

    public boolean isExceeded(double spending) {
        return spending > limit;
    }
}
