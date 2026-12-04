/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TrackerExpenseApp;

/**
 *
 * @author Naurah Rahayu
 */
import java.time.LocalDate;

public class Transaction {
    protected int transactionId;
    protected LocalDate date;
    protected double amount;
    protected String description;
    protected Category category;
    
    public Transaction(int transactionId, LocalDate date, double amount, String description, Category category){
        this.transactionId = transactionId;
        this.date = date;
        this.amount = amount;
        this. description = description;
        this.category = category;
    }
    
    public double getAmount(){
        return amount;
    }

    public String getType(){
        return "Transaction" ;
    }
    public LocalDate getDate(){
        return date;
    }
    public String getDescription(){
        return description;
    }
    public Category getCategory(){
        return category;
    }
    public int getTransactionId(){
        return transactionId;
    }
    
    public String getDetails(){
        return "ID: " + transactionId + "| Description: " + description + ", Amount: RM" + amount + ", Date: " + date;
    }
    
    public String toFileString(){
        return transactionId + "|" + date + "|" + amount + "|" + description + "|" + category.getCategoryName();
    }
}

