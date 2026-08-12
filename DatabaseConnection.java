package com.student.util;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {
    private static String url = "jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static String user = "root";
    private static String password = "1234";
    private static String driver = "com.mysql.cj.jdbc.Driver";

    static {
        try (InputStream input = new FileInputStream("db.properties")) {
            Properties prop = new Properties();
            prop.load(input);
            if (prop.getProperty("db.url") != null) url = prop.getProperty("db.url");
            if (prop.getProperty("db.user") != null) user = prop.getProperty("db.user");
            if (prop.getProperty("db.password") != null) password = prop.getProperty("db.password");
            if (prop.getProperty("db.driver") != null) driver = prop.getProperty("db.driver");
        } catch (Exception ignored) {
            // Keep default values if file not found
        }
    }

    public static Connection getConnection() {
        try {
            // Load Driver Class
            Class.forName(driver);

            // Get Connection
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
            return null;
        }
    }
}



