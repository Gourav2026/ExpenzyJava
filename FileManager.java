import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

public class FileManager {
    private final Path transactionFile =
        Paths.get("transactions.csv");
    private final Path budgetFile =
        Paths.get("budget.txt");

    public List<Transaction> loadTransactions() {
        List<Transaction> list = new ArrayList<>();

        if (!Files.exists(transactionFile)) {
            return list;
        }

        try (BufferedReader br = Files.newBufferedReader(
                transactionFile)) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] p = line.split(",", 6);
                    if (p.length != 6) continue;

                    String type = p[0];
                    int id = Integer.parseInt(p[1]);
                    double amount = Double.parseDouble(p[2]);
                    String description = p[3];
                    LocalDate date = LocalDate.parse(p[4]);
                    String detail = p[5];

                    if (type.equals("INCOME")) {
                        list.add(new Income(id, amount,
                            description, date, detail));
                    } else if (type.equals("EXPENSE")) {
                        list.add(new Expense(id, amount,
                            description, date, detail));
                    }
                } catch (Exception ignored) {
                    // Skip a damaged or invalid record.
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read transactions: "
                + e.getMessage());
        }
        return list;
    }

    public void saveTransactions(List<Transaction> list) {
        try (BufferedWriter bw = Files.newBufferedWriter(
                transactionFile)) {
            for (Transaction t : list) {
                bw.write(t.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save transactions: "
                + e.getMessage());
        }
    }

    public Budget loadBudget() {
        if (!Files.exists(budgetFile)) return null;

        try {
            List<String> lines = Files.readAllLines(budgetFile);
            if (lines.size() >= 2) {
                return new Budget(
                    YearMonth.parse(lines.get(0)),
                    Double.parseDouble(lines.get(1)));
            }
        } catch (Exception e) {
            System.out.println("Could not read budget.");
        }
        return null;
    }

    public void saveBudget(Budget budget) {
        try {
            Files.write(budgetFile, Arrays.asList(
                budget.getMonth().toString(),
                String.valueOf(budget.getLimit())));
        } catch (IOException e) {
            System.out.println("Could not save budget: "
                + e.getMessage());
        }
    }
}
