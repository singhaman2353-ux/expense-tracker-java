// ExpenseManager.java
// Created by Aman Singh

import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseManager {

    private ArrayList<Expense> expenses = new ArrayList<>();
    private double budget;

    public ExpenseManager(double budget) {
        this.budget = budget;
    }

    public void addExpense(String category, double amount, String note) {
        expenses.add(new Expense(category, amount, note));
        System.out.println("✅ Expense added!");
        checkBudget();
    }

    public void showAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses added yet.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        for (int i = 0; i < expenses.size(); i++) {
            System.out.println((i + 1) + ". " + expenses.get(i));
        }
    }

    public void showSummary() {
        HashMap<String, Double> summary = new HashMap<>();
        double total = 0;

        for (Expense e : expenses) {
            summary.put(e.getCategory(), summary.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
            total += e.getAmount();
        }

        System.out.println("\n--- Monthly Summary ---");
        for (String cat : summary.keySet()) {
            System.out.println(cat + " : Rs." + summary.get(cat));
        }
        System.out.println("Total Spent : Rs." + total);
        System.out.println("Budget Left : Rs." + (budget - total));
    }

    private void checkBudget() {
        double total = 0;
        for (Expense e : expenses) total += e.getAmount();
        if (total >= budget * 0.9) {
            System.out.println("⚠️  Warning Aman! You are close to your monthly budget limit!");
        }
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }
}
