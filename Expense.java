// Expense.java
// Created by Aman Singh

public class Expense {

    private String category;
    private double amount;
    private String note;

    public Expense(String category, double amount, String note) {
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getNote() { return note; }

    @Override
    public String toString() {
        return category + " | Rs." + amount + " | " + note;
    }
}
