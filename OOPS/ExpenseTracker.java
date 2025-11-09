import java.util.List;
import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        manager.getExpenses().addAll(ExpenseStorage.loadExpenses());

        while (true) {
            System.out.println("\nExpense Tracker Menu:");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Total Expenses");
            System.out.println("4. Save & Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid input. Please enter a number from 1-4.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = scanner.nextLine().trim();
                    System.out.print("Enter description: ");
                    String desc = scanner.nextLine().trim();
                    System.out.print("Enter amount: ");
                    String amountStr = scanner.nextLine().trim();
                    try {
                        double amount = Double.parseDouble(amountStr);
                        manager.addExpense(new Expense(date, desc, amount));
                        System.out.println("Expense added!");
                    } catch (NumberFormatException nfe) {
                        System.out.println("Amount must be a valid number.");
                    }
                    break;
                case 2:
                    List<Expense> expenses = manager.getExpenses();
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded.");
                    } else {
                        for (Expense e : expenses) {
                            System.out.println(e);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Total Expenses: " + manager.getTotalExpenses());
                    break;
                case 4:
                    ExpenseStorage.saveExpenses(manager.getExpenses());
                    System.out.println("Saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please select from the menu.");
            }
        }
    }
}


