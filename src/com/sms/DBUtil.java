package com.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/sms_db?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // set DB password if any

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // try to initialize DB structure after driver loaded
            initializeDatabase();
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Add connector jar to classpath.");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Create database/table if missing
    private static void initializeDatabase() throws SQLException {
        // Connect to server without specifying DB to allow CREATE DATABASE if needed
        String serverUrl = URL;
        // remove "/sms_db" portion to connect to server (simple approach)
        if (serverUrl.contains("/sms_db")) {
            serverUrl = serverUrl.replace("/sms_db", "/");
        }
        try (Connection conn = DriverManager.getConnection(serverUrl, USER, PASS);
             Statement stmt = conn.createStatement()) {
            // create database if not exists
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS sms_db");
        }

        // Now connect to the sms_db and create the table if not exists
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            String createTable = "CREATE TABLE IF NOT EXISTS students ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "roll_no VARCHAR(50) UNIQUE,"
                    + "first_name VARCHAR(100),"
                    + "last_name VARCHAR(100),"
                    + "dob DATE,"
                    + "gender VARCHAR(10),"
                    + "email VARCHAR(150) UNIQUE,"
                    + "mobile VARCHAR(30),"
                    + "address TEXT"
                    + ")";
            stmt.executeUpdate(createTable);
        }
    }
}
