// Main.java
// Personal Expense Tracker
// Created by Aman Singh

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("   Welcome Aman to Your Expense Tracker!");
        System.out.println("====================================");
        System.out.print("Enter your monthly budget (Rs.): ");
        double budget = sc.nextDouble();
        sc.nextLine();

        ExpenseManager manager = new ExpenseManager(budget);

        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Monthly Summary");
            System.out.println("4. Save & Exit");
            System.out.print("Choose (1-4): ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Category (Food/Travel/Shopping/Other): ");
                String cat = sc.nextLine();
                System.out.print("Amount (Rs.): ");
                double amt = sc.nextDouble();
                sc.nextLine();
                System.out.print("Note (e.g. lunch with friends): ");
                String note = sc.nextLine();
                manager.addExpense(cat, amt, note);

            } else if (choice == 2) {
                manager.showAllExpenses();

            } else if (choice == 3) {
                manager.showSummary();

            } else if (choice == 4) {
                FileHandler.saveToFile(manager.getExpenses());
                System.out.println("Goodbye Aman! Keep tracking 💪");
                break;

            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}
