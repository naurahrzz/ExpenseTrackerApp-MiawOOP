/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TrackerExpenseApp;
import java.util.ArrayList;
/**
 * Represents a system user with account credentials, budget settings, and transactions.
 * @author Naurah Rahayu
 */
public class User {
    private int userId;
    private String username;
    private String password;
    private String email;
    private double monthlyBudget;
    private ArrayList<Transaction> Transactions;
    
    
public User(int userId, String username, String password, String email){
    this.userId = userId;
    this.username = username;
    this.password = password;
    this.email = email;
    this.monthlyBudget = 0.0;
    this.Transactions = new ArrayList<>();
    
}

//getter and setter
public int getUserId (){
    return userId;
}
public String getUsername(){
    return username;
}
public String getPassword(){
    return password;
}
public String getEmail(){
    return email;
}
public double getMonthlyBudget(){
    return monthlyBudget;
}
public void setMonthlyBudget( double monthlyBudget){
   this.monthlyBudget = monthlyBudget;
}
public ArrayList<Transaction> getTransactions(){
    return Transactions;
}
public ArrayList<Transaction> setTransactions(ArrayList<Transaction> transactions){
        return Transactions;
}

public boolean register() {
        return username != null && !username.isEmpty()
                && password != null && !password.isEmpty()
                && email != null && !email.isEmpty();
    }
public boolean login(String inputUsername, String inputPassword){
   return this.username.equals(inputUsername) && this.password.equals(inputPassword);
}
public void addTransaction (Transaction t){
    Transactions.add(t);
}    
public void editTransaction (int transactionId, Transaction updated){
    for (int i = 0; i < Transactions.size(); i++) {
        if (Transactions.get(i).getTransactionId() == transactionId) {
            Transactions.set(i, updated);
            break;
  }
} 
}
public void deleteTransaction(int transactionId) {
        for (int i = 0; i < Transactions.size(); i++) {
            if (Transactions.get(i).getTransactionId() == transactionId) {
                Transactions.remove(i);
                break;
            }
        }
}
public double getTotalIncome() {
        double total = 0.0;
        for (Transaction t : Transactions) {
            if (t.getType().equals("Income")) {
            total += t.getAmount();
            }
        }
        return total;
    }
public double getTotalExpense() {
    double total = 0.0;
    for (Transaction t : Transactions) {
        if (t.getType().equals("Expense")) {
            total += t.getAmount();
        }
    }
    return total;
}
public double calculateBalance(){
    return getTotalIncome() - getTotalExpense();
    
}
}

    


