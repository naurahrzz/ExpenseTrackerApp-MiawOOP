/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TrackerExpenseApp;

/**
 *
 * @author Naurah Rahayu
 */
public class Category {
   private int categoryId;
   private String categoryName;
   private String type;
   private double budgetLimit;
   
   public Category(int categoryId, String categoryName, String type, double budgetLimit){
       this.categoryId = categoryId;
       this.categoryName = categoryName;
       this.type = type;
       this.budgetLimit = budgetLimit;
   }
   public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }
    
    public String getType() {
        return type;
    }

    public double getBudgetLimit() {
        return budgetLimit;
    }

    // Setters
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setBudgetLimit(double budgetLimit) {
        this.budgetLimit = budgetLimit;
    }

    public boolean isOverBudget(double spent) {
        return spent > budgetLimit;
    }
}

