package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionUtil {
    private static Connection connection = null;
    private static final String PROPERTY_FILE = "darkstore/src/main/resources/db.properties";

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String connString = PropertyUtil.getConnectionString(PROPERTY_FILE);

                if (connString != null) {
                    connection = DriverManager.getConnection(connString);
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }

        return connection;
    }
}
