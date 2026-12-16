package org.example.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtil {
    public static String getConnectionString(String propertyFileName) {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream(propertyFileName)) {
            props.load(fis);

            String hostname = props.getProperty("hostname");
            String port = props.getProperty("port");
            String dbName = props.getProperty("dbname");
            String username = props.getProperty("username");
            String password = props.getProperty("password");

            return "jdbc:mysql://" + hostname + ":" + port + "/" + dbName + "?user=" + username + "&password=" + password;

        } catch (IOException e) {
            System.out.println("Error reading database properties file: " + e.getMessage());
            return null;
        }
    }
}
