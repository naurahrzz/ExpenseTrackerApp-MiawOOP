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

public class Expense extends Transaction {
    private String paymentMethod;
    private String merchant;
    private boolean isEssential;
    
    public Expense(int transactionId, LocalDate date, double amount, String description, Category category, String paymentMethod, String merchant, boolean isEssential){
        super(transactionId, date, amount, description, category);
        this.paymentMethod = paymentMethod;
        this.merchant = merchant;
        this.isEssential = isEssential;
    }
    
    @Override
    public String getDetails(){
        return super.getDetails() + ", Payment Method: " + paymentMethod + ", Merchant: " + merchant + ", Essential: " + isEssential;
    }
    
    @Override
    public String getType(){
        return "Expense";
    }
    public String getPaymentMethod() {
    return paymentMethod;
}
    public String getMerchant() {
    return merchant;
}
    public boolean isEssential() {
    return isEssential; 
}
    
}

