package org.example.main;

import org.example.operations.*;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.util.Scanner;

public class DarkStoreMain {
    static Scanner sc = new Scanner(System.in);
    static void main() {
        try{
            Connection conn = DBConnectionUtil.getConnection();
            if (conn != null) {
                System.out.println("Connected to DarkStore database successfully!");
            } else {
                System.out.println("Failed to connect to database.");
            }

            boolean flag = true;
            while(flag){
                System.out.println("---- Quick Commerce DarkStore Application ----");
                System.out.println("1. Customer Operations");
                System.out.println("2. Product Operations");
                System.out.println("3. DarkStore Operations");
                System.out.println("4. Rider Operations");
                System.out.println("5. Order Operations");
                System.out.println("6. OrderItem Operations");
                System.out.println("7. Coupon Operations");
                System.out.println("8. StockBatch Operations");
                System.out.println("9. Key Functionality Operations");
                System.out.println("0.Exit the Program");
                System.out.println();
                System.out.println("Enter the Option : ");
                int option = Integer.parseInt(sc.nextLine());
                switch(option){
                    case 1 ->{
                        CustomerOperation.performOperation(sc);
                    }
                    case 2->{
                        ProductOperation.performOperation(sc);
                    }
                    case 3->{
                        DarkStoreOperation.performOperation(sc);
                    }
                    case 4->{
                        RiderOperation.performOperation(sc);
                    }
                    case 5 ->{
                        OrderOperation.performOperation(sc);
                    }
                    case 6 ->{
                        OrderItemOperation.performOperation(sc);
                    }
                    case 7 ->{
                        CouponOperation.performOperation(sc);
                    }
                    case 8 ->{
                        StockBatchOperation.performOperation(sc);
                    }
                    case 9 ->{
                        KeyFeatureOperation.performOperation(sc);
                    }
                    case 0 ->{
                        System.out.println("Exit from th operations");
                        flag = false;
                    }
                    default->{
                        System.out.println("Invalid Option");
                        flag = false;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
