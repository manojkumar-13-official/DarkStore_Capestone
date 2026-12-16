package org.example.main;

import org.example.util.DBConnectionUtil;

import java.sql.Connection;

public class DarkstoreMain {
    static void main() {
        try{
            Connection conn = DBConnectionUtil.getConnection();
            if (conn != null) {
                System.out.println("Connected to DarkStore database successfully!");
            } else {
                System.out.println("Failed to connect to database.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
