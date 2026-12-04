/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TrackerExpenseApp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Naurah Rahayu
 */
public class ExpenseTrackerApp {

    private ArrayList<User> users;
    private User currentUser;
    private FileHandler fileHandler;

    public ExpenseTrackerApp() {
        this.fileHandler = new FileHandler();
        this.users = fileHandler.loadUsers();
    }    
    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            if (currentUser == null) {
                System.out.println("\n=== Expense Tracker Draft Menu ===");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        handleRegister(scanner);
                        break;
                    case "2":
                        handleLogin(scanner);
                        break;
                    case "3":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } else {
                showDashboardMenu(scanner);
            }
        }

        scanner.close();
        System.out.println("Exiting draft app.");
    }

    private void handleRegister(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Monthly Budget (RM): ");
        double budget = Double.parseDouble(scanner.nextLine().trim());

        int nextId = users.size() + 1;
        for (User u : users) {
            if (u.getUserId() >= nextId) {
                nextId = u.getUserId() + 1;
            }
        }

        User newUser = new User(nextId, username, password, email);
        newUser.setMonthlyBudget(budget);

        if (newUser.register()) {
            users.add(newUser);
            fileHandler.saveUsers(users);
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed. Please fill in all fields.");
        }
    }

    private void handleLogin(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        for (User u : users) {
            if (u.login(username, password)) {
                currentUser = u;
                fileHandler.loadTransactions(currentUser);
                System.out.println("Login successful! Welcome, " + currentUser.getUsername());
                return;
            }
        }
        System.out.println("Invalid credentials.");
    }

    private void showDashboardMenu(Scanner scanner) {
        double totalIncome = currentUser.getTotalIncome();
        double totalExpense = currentUser.getTotalExpense();
        double balance = currentUser.calculateBalance();

        System.out.println("\n=== Dashboard (" + currentUser.getUsername() + ") ===");
        System.out.printf("Total Income  : RM %.2f%n", totalIncome);
        System.out.printf("Total Expense : RM %.2f%n", totalExpense);
        System.out.printf("Balance       : RM %.2f%n", balance);
        System.out.printf("Monthly Budget: RM %.2f%n", currentUser.getMonthlyBudget());

        if (currentUser.getMonthlyBudget() > 0 && totalExpense > currentUser.getMonthlyBudget()) {
            System.out.println("[!] Alert: You have exceeded your monthly budget!");
        }

        System.out.println("\n1. View Transactions");
        System.out.println("2. Add Sample Income");
        System.out.println("3. Add Sample Expense");
        System.out.println("4. Delete Transaction by ID");
        System.out.println("5. Save & Logout");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                for (Transaction t : currentUser.getTransactions()) {
                    System.out.println(t.getDetails());
                }
                break;
            case "2": {
                int nextId = currentUser.getTransactions().size() + 1;
                Category cat = new Category(1, "Allowance", "Income", 0.0);
                Income inc = new Income(nextId, LocalDate.now(), 500.0, "Allowance", cat, "Family", false);
                currentUser.addTransaction(inc);
                System.out.println("Added sample income.");
                break;
            }
            case "3": {
                int nextId = currentUser.getTransactions().size() + 1;
                Category cat = new Category(2, "Food & Dining", "Expense", 500.0);
                Expense exp = new Expense(nextId, LocalDate.now(), 25.0, "Lunch", cat, "QR", "Cafe", true);
                currentUser.addTransaction(exp);
                System.out.println("Added sample expense.");
                if (cat.isOverBudget(exp.getAmount())) {
                    System.out.println("[!] Category budget warning: " + cat.getCategoryName());
                }
                break;
            }
            case "4": {
                System.out.print("Enter Transaction ID to delete: ");
                int id = Integer.parseInt(scanner.nextLine().trim());
                currentUser.deleteTransaction(id);
                System.out.println("Deleted transaction ID " + id + " (if it existed).");
                break;
            }
            case "5":
                fileHandler.saveUsers(users);
                fileHandler.saveTransactions(currentUser);
                currentUser = null;
                System.out.println("Data saved. Logged out.");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    public static void main(String[] args) {
        new ExpenseTrackerApp().run();
    }
}
    
    
    
    

