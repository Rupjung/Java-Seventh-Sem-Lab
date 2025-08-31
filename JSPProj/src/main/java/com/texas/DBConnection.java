package com.texas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/java_advanced_java";
    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "Sequel88@#";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
    }
}
