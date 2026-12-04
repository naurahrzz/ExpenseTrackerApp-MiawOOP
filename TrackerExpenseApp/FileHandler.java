  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TrackerExpenseApp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandler {

    private static final String USER_FILE = "users.txt";
    private static final String TRANS_FILE = "transactions.txt";

    // Save users to USER_FILE
    // Format: userId|username|password|email|monthlyBudget
    public void saveUsers(ArrayList<User> users) {
        if (users == null) {
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (User u : users) {
                writer.write(u.getUserId() + "|"
                        + u.getUsername() + "|"
                        + u.getPassword() + "|"
                        + u.getEmail() + "|"
                        + u.getMonthlyBudget());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save users: " + e.getMessage());
        }
    }

    // Load users from USER_FILE
    public ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        File file = new File(USER_FILE);
        if (!file.exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    int userId = Integer.parseInt(parts[0]);
                    String username = parts[1];
                    String password = parts[2];
                    String email = parts[3];
                    double budget = Double.parseDouble(parts[4]);

                    User user = new User(userId, username, password, email);
                    user.setMonthlyBudget(budget);
                    users.add(user);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Failed to load users: " + e.getMessage());
        }

        return users;
    }

    // Save transactions for a user to TRANS_FILE
    // Format:
    // INCOME|userId|transactionId|date|amount|description|categoryId|categoryName|categoryType|budgetLimit|source|isRecurring
    // EXPENSE|userId|transactionId|date|amount|description|categoryId|categoryName|categoryType|budgetLimit|paymentMethod|merchant|isEssential
    public void saveTransactions(User user) {
        if (user == null) {
            return;
        }

        ArrayList<String> otherUserLines = new ArrayList<>();
        File file = new File(TRANS_FILE);

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] parts = line.split("\\|");
                    if (parts.length > 1 && Integer.parseInt(parts[1]) != user.getUserId()) {
                        otherUserLines.add(line);
                    }
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Failed to read existing transactions: " + e.getMessage());
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : otherUserLines) {
                writer.write(line);
                writer.newLine();
            }

            for (Transaction t : user.getTransactions()) {
                Category cat = t.getCategory();
                int catId = (cat != null) ? cat.getCategoryId() : 0;
                String catName = (cat != null) ? cat.getCategoryName() : "General";
                String catType = (cat != null) ? cat.getType() : t.getType();
                double catBudget = (cat != null) ? cat.getBudgetLimit() : 0.0;

                String base = user.getUserId() + "|"
                        + t.getTransactionId() + "|"
                        + t.getDate() + "|"
                        + t.getAmount() + "|"
                        + t.getDescription() + "|"
                        + catId + "|"
                        + catName + "|"
                        + catType + "|"
                        + catBudget;

                if (t instanceof Income) {
                    Income inc = (Income) t;
                    writer.write("INCOME|" + base + "|" + inc.getSource() + "|" + inc.isRecurring());
                    writer.newLine();
                } else if (t instanceof Expense) {
                    Expense exp = (Expense) t;
                    writer.write("EXPENSE|" + base + "|"
                            + exp.getPaymentMethod() + "|"
                            + exp.getMerchant() + "|"
                            + exp.isEssential());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to save transactions: " + e.getMessage());
        }
    }

    // Load transactions for a user from TRANS_FILE
    public void loadTransactions(User user) {
        if (user == null) {
            return;
        }

        ArrayList<Transaction> loaded = new ArrayList<>();
        File file = new File(TRANS_FILE);
        if (!file.exists()) {
            user.setTransactions(loaded);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length < 10) {
                    continue;
                }

                String type = parts[0];
                int userId = Integer.parseInt(parts[1]);
                if (userId != user.getUserId()) {
                    continue;
                }

                int id = Integer.parseInt(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);
                double amount = Double.parseDouble(parts[4]);
                String description = parts[5];

                int catId = Integer.parseInt(parts[6]);
                String catName = parts[7];
                String catType = parts[8];
                double catBudget = Double.parseDouble(parts[9]);
                Category category = new Category(catId, catName, catType, catBudget);

                if ("INCOME".equals(type) && parts.length >= 12) {
                    String source = parts[10];
                    boolean recurring = Boolean.parseBoolean(parts[11]);
                    loaded.add(new Income(id, date, amount, description, category, source, recurring));
                } else if ("EXPENSE".equals(type) && parts.length >= 13) {
                    String paymentMethod = parts[10];
                    String merchant = parts[11];
                    boolean essential = Boolean.parseBoolean(parts[12]);
                    loaded.add(new Expense(id, date, amount, description, category, paymentMethod, merchant, essential));
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Failed to load transactions: " + e.getMessage());
        }

        user.setTransactions(loaded);
    }
}