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

public class Income extends Transaction {
    private String source;
    private boolean isRecurring;
    
    public Income(int transactionId, LocalDate date, double amount, String description, Category category, String source, boolean isRecurring){
        super(transactionId, date, amount, description, category);
        this.source = source;
        this.isRecurring = isRecurring;
    }
    
    @Override
    public String getDetails(){
        return super.getDetails() + ", Source: " + source + ", Recurring: " + isRecurring;
    }
    
    @Override
    public String getType(){
        return "Income";
    }   
    public String getSource(){
        return source;
    }
    public boolean isRecurring() {
         return isRecurring;
    }
}

