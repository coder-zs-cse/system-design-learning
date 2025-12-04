package com.zubin.db;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties props = new Properties();
        try {
            // Try to load from classpath (works for both main and test)
            InputStream inputStream = ConnectionFactory.class
                    .getClassLoader()
                    .getResourceAsStream("application.properties");

            if (inputStream != null) {
                props.load(inputStream);
                inputStream.close();
            }
        } catch (Exception e) {
            System.err.println("Warning: Could not load application.properties: " + e.getMessage());
        }

        // Use properties file values, fallback to system properties, then to defaults
        URL = props.getProperty("db.url",
                System.getProperty("db.url", "jdbc:postgresql://localhost:5432/system_design_lab"));
        USER = props.getProperty("db.username",
                System.getProperty("db.username", "postgres"));
        PASSWORD = props.getProperty("db.password",
                System.getProperty("db.password", "admin"));
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
