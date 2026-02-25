// FileHandler.java
// Created by Aman Singh

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHandler {

    public static void saveToFile(ArrayList<Expense> expenses) {
        try {
            FileWriter fw = new FileWriter("expenses.txt");
            for (Expense e : expenses) {
                fw.write(e.toString() + "\n");
            }
            fw.close();
            System.out.println("💾 Data saved to expenses.txt");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
