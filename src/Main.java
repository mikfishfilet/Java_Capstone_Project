import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {

    static ArrayList<Transaction> transactions = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static final String FILE_NAME = "transaction.txt";

    public static void main(String[] args) {

        boolean running = true;

        loadTransactions();

        System.out.println("=========================");
        System.out.println("Personal Budget Tracker");
        System.out.println("=========================");

        while (running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Budget Summary");
            System.out.println("Exit");
            System.out.println("Choose an option please: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    addTransaction("Income");
                    break;

                case "2":
                    addTransaction("Expense");
                    break;

                case "3":
                    viewTransaction();
                    break;
                case "4":
                    viewBudgetSummary();
                    break;
                case "5":
                    saveTransaction();
                    running = false;
                    System.out.println("Thank you for using Personal Budget Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again!");
            }
        }
    }

    public static void addTransaction(String type) {

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter amount: $");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero");
                return;
            }

            Transaction transaction = new Transaction(
                    description, category, amount, type);

            transactions.add(transaction);

            System.out.println(type + " added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
        }
    }

    public static void viewTransaction() {
        System.out.println("\n========= ALL TRANSACTIONS =========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions have been recorded yet.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }

        System.out.println("========================");
    }

    public static void viewBudgetSummary() {

        double totalIncome = 0;
        double totalExpenses = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getType().equalsIgnoreCase("Income")) {
                totalIncome += transaction.getAmount();
            } else if (transaction.getType().equalsIgnoreCase("Expense")) {
                totalExpenses += transaction.getAmount();
            }
        }

        double remainingBalance = totalIncome - totalExpenses;

        System.out.println("\n========= BUDGET SUMMARY =========");
        System.out.printf("Total Income:       $%.2f%n", totalIncome);
        System.out.printf("Total Expenses:     $%.2f%n", totalExpenses);
        System.out.printf("Remaining Balance: $%.2f%n", remainingBalance);
        System.out.println("====================================");
    }

    public static void saveTransaction() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Transaction transaction : transactions) {

                writer.println(
                                transaction.getDescription() + "|" +
                                transaction.getCategory() + "|" +
                                transaction.getAmount() + "|" +
                                transaction.getType()
                );
            }

            System.out.println("Transactions saved successfully!");
        }catch (IOException e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }
    public static void loadTransactions(){

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) !=null) {

                String[] parts = line.split("\\|");
                if (parts.length == 4) {

                    String description = parts[0];
                    String category = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String type = parts[3];

                    Transaction transaction = new Transaction(
                            description, category, amount, type
                    );

                    transactions.add(transaction);
                }
            }

        } catch (FileNotFoundException e) {


        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
    }
}