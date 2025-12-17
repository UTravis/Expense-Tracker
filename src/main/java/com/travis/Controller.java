package com.travis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    // Create Expense
    public void createExpense(Expense expense){
        String createQuery = "INSERT INTO expense_tracker (item, amount_spent, date) VALUES (?, ?, ?)";
        try (Connection con = DBConnector.connect();
            PreparedStatement pstmt = con.prepareStatement(createQuery)) {
            
            pstmt.setString(1, expense.getItem());
            pstmt.setInt(2, expense.getAmountSpent());
            pstmt.setString(3, expense.getDate());

            pstmt.executeUpdate();
            System.out.println("Expense has been entered successfully!!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Read all Expenses
    public List<Expense> getAllExpenses(){
        String readQuery = "SELECT * FROM expense_tracker";
        List<Expense> expenses = new ArrayList<>();

        try (Connection con = DBConnector.connect();
            Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(readQuery)) {

            while (rs.next()) {
                expenses.add(new Expense(
                    rs.getInt("id"),
                    rs.getInt("amount_spent"),
                    rs.getString("item"),
                    rs.getString("date")
                ));
            }
            return expenses;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    // Update an Expense
    public void updateExpense(Expense expense){
        String updateQuery = "UPDATE expense_tracker SET amount_spent = ?, item = ?, date = ? WHERE id = ?";

        try (Connection con = DBConnector.connect();
            PreparedStatement pstmt = con.prepareStatement(updateQuery)) {

            pstmt.setInt(1, expense.getAmountSpent());
            pstmt.setString(2, expense.getItem());
            pstmt.setString(3, expense.getDate());
            pstmt.setInt(4, expense.getId());

            pstmt.executeUpdate();
            System.out.println("Expense has been updated successfully!!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    // Delete an Expense
    public void deleteExpense(int id){
        String deleteQuery = "DELETE FROM expense_tracker WHERE id = ?";

        try (Connection con = DBConnector.connect();
            PreparedStatement pstmt = con.prepareStatement(deleteQuery)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Expense was deleted successfully");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Delete/Wipe all saved expense data from the database
    public void deleteAllExpenseData(){
        String deleteAllQuery = "DELETE FROM expense_tracker";

        try (Connection con = DBConnector.connect();
            Statement stmt = con.createStatement();) {
            
            stmt.executeUpdate(deleteAllQuery);
            System.out.println("Ready to take new expenses");
        } catch (SQLException e) {
                System.out.println(e.getMessage());

        }
    }
}