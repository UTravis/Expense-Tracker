package com.travis;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Controller controller = new Controller();

        List<Integer> allAmountSpent = new ArrayList<>();
        int totalAmountSpent = 0;

        String budget = null;
        int loopCounter = 0;

        // Clearing the database
        controller.deleteAllExpenseData();

        while (true) {
            System.out.println("\n==== EXPENSE TRACKER ====");
            System.out.println("1. Track Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. See Current Balance");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1 -> {
                    if(loopCounter < 1) {
                        System.out.println("Enter your total budget");
                        budget = scanner.nextLine();
                    }

                    System.out.println("Enter amount spent");
                    int amountSpent = Integer.parseInt(scanner.nextLine());
                    
                    System.out.println("Enter name of item purchased");
                    String item = scanner.nextLine();

                    System.out.println("Enter date of purchase: (d-m-y)");
                    String date = scanner.nextLine();

                    // calculating amount left
                    allAmountSpent.add(amountSpent);

                    for (Integer integer : allAmountSpent) {
                        totalAmountSpent += integer;
                    }
                    System.out.println(totalAmountSpent);
                    controller.createExpense(new Expense(
                        amountSpent,
                        item,
                        date
                    ));

                    String totalAmountSpentStr = Integer.toString(totalAmountSpent);

                    // Saving budget to file
                    FileSaver.writeBudgetToFile(budget, totalAmountSpentStr);
                }

                case 2 -> {
                    List<Expense> expenses = controller.getAllExpenses();
                    
                    for(Expense expense : expenses){
                        //TODO: Add amount left
                        System.out.println("ID: " + expense.getId() + "| Item bought: " + expense.getItem() + "| Amount Spent: $" + expense.getAmountSpent() + "| Amount Left: $" );
                    }
                }

                case 3 -> {
                    System.out.println("Enter the ID of the expense to be updated");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.println("Update name of item purchased");
                    String item = scanner.nextLine();

                    System.out.println("Update amount spent");
                    int amountSpent = Integer.parseInt(scanner.nextLine());

                    System.out.println("Enter date of purchase: (d-m-y)");
                    String date = scanner.nextLine();

                    controller.updateExpense(new Expense(
                        id,
                        amountSpent,
                        item,
                        date
                    ));
                }

                case 4 -> {
                    System.out.println("Enter the ID of the expense to be deleted");
                    int id = Integer.parseInt(scanner.nextLine());

                    controller.deleteExpense(id);
                }

                case 5 -> {
                    String savedBudget = FileSaver.readBudgetFromFile();
                    String amountSpent = FileSaver.readAmountSpentFromFile();

                    int amountLeft = (Integer.parseInt(savedBudget) - Integer.parseInt(amountSpent));

                    System.out.println("\n###### Initial Budget #######");
                    System.out.println("$"+savedBudget);
                    System.out.println("\n###### Total Amount Spent #######");
                    System.out.println("$"+totalAmountSpent);
                    System.out.println("\n###### Amount Left #######");
                    System.out.println("$"+amountLeft);
                }

                case 6 -> {
                    System.out.println("\n Closing expense tracker app ...\nBye!");
                    scanner.close();
                    return;
                }

                default -> System.out.println("Invalid input");
            }
            loopCounter++;
        }
    }
}