package com.travis;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {
    private static final String filePath = "expenses.txt";

    // Write to file
    public static void writeBudgetToFile(String budget, String amount_spent){
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
            writer.write("######### TOTAL BUDGET #########\n");
            writer.write(budget);
            writer.write("\n######### TOTAL SPENT #########\n");
            writer.write(amount_spent);

            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read budget from file
    public static String readBudgetFromFile(){
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            
            String line;
            int lineCounter = 1;
            String budget = "";

            while((line = reader.readLine()) != null){
                if(lineCounter == 2){
                    budget = line;
                }
                lineCounter++;
            }
            
            reader.close();
            return budget;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Read total spent from file
    public static String readAmountSpentFromFile(){
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            
            String line;
            int lineCounter = 1;
            String amountSpent = "";

            while((line = reader.readLine()) != null){
                if(lineCounter == 4){
                    amountSpent = line;
                }
                lineCounter++;
            }
            
            reader.close();
            return amountSpent;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
