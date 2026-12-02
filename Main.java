import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileManager files = new FileManager();
        FinanceManager manager = new FinanceManager(files);
        Budget budget = files.loadBudget();

        while (true) {
            System.out.println("\n=== EXPENZY ===");
            System.out.println("1. Add income");
            System.out.println("2. Add expense");
            System.out.println("3. View summary");
            System.out.println("4. Category analysis");
            System.out.println("5. Set monthly budget");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine();
            try {
                switch (choice) {
                    case "1":
                        addTransaction(sc, manager, true);
                        break;
                    case "2":
                        addTransaction(sc, manager, false);
                        break;
                    case "3":
                        showSummary(manager);
                        break;
                    case "4":
                        showCategories(manager);
                        break;

                    case "5":
                        System.out.print("Budget month (YYYY-MM): ");
                        YearMonth month = YearMonth.parse(
                            sc.nextLine());
                        System.out.print("Budget amount: ");
                        double limit = Double.parseDouble(
                            sc.nextLine());
                        budget = new Budget(month, limit);
                        files.saveBudget(budget);
                        System.out.println("Budget saved.");
                        break;
                    case "6":
                        System.out.println("Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            if (budget != null) {
                double spent = manager.expensesForMonth(
                    budget.getMonth());
                if (budget.isExceeded(spent)) {
                    System.out.println("WARNING: monthly budget "
                        + "exceeded!");
                }
            }
        }
    }

    private static void addTransaction(
            Scanner sc, FinanceManager manager, boolean income)
            throws Exception {
        System.out.print("Amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        Transaction t;
        if (income) {
            System.out.print("Income source: ");
            String source = sc.nextLine();
            t = new Income(manager.nextId(), amount,
                description, date, source);
        } else {
            System.out.print("Category: ");
            String category = sc.nextLine();
            t = new Expense(manager.nextId(), amount,
                description, date, category);
        }

        manager.addTransaction(t);
        System.out.println("Transaction saved.");
    }

    private static void showSummary(FinanceManager manager) {
        System.out.printf("Total income:   ₹%.2f%n",
            manager.getTotalIncome());
        System.out.printf("Total expenses: ₹%.2f%n",
            manager.getTotalExpenses());
        System.out.printf("Balance:        ₹%.2f%n",
            manager.getBalance());
    }

    private static void showCategories(
            FinanceManager manager) {
        System.out.println("Expenses by category:");
        for (Map.Entry<String, Double> entry :
                manager.categoryTotals().entrySet()) {
            System.out.printf("%s: ₹%.2f%n",
                entry.getKey(), entry.getValue());
        }
    }
}
