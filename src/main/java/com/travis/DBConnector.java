package com.travis;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {
    private static final String URL = "jdbc:mysql://localhost:3306/javatest";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static Connection connect(){
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("Database Connection Failed:");
            return null;
        }
    }
}
