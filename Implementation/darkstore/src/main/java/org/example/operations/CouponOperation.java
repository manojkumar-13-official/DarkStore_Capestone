package org.example.operations;

import org.example.dao.classes.CouponDaoImpl;
import org.example.dao.interfaces.CouponDao;
import org.example.entity.Coupon;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class CouponOperation {

    public static void performOperation(Scanner sc) {
        CouponDao service = new CouponDaoImpl();
        boolean flag = true;

        while (flag) {
            System.out.println("---- Coupon Operation ----");
            System.out.println("1. Display Coupon By Id");
            System.out.println("2. Display All Coupons");
            System.out.println("3. Add New Coupon");
            System.out.println("4. Update Coupon");
            System.out.println("5. Delete Coupon");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Coupon Id to fetch : ");
                    int couponId = Integer.parseInt(sc.nextLine());

                    Coupon coupon = service.getCouponById(couponId);

                    if (coupon == null) {
                        System.out.println("No Coupon Available");
                    } else {
                        System.out.println(coupon.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Coupon Records");
                    List<Coupon> couponsList = service.getAllCoupons();

                    if (couponsList.isEmpty()) {
                        System.out.println("No Coupons Available");
                    } else {
                        for (Coupon coupon : couponsList) {
                            System.out.println(coupon.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Coupon Details");

                    System.out.println("Enter Coupon Code : ");
                    String code = sc.nextLine().trim().toLowerCase();

                    System.out.println("Enter Validity Date (yyyy-MM-dd) : ");
                    LocalDate validity = LocalDate.parse(sc.nextLine().trim());

                    System.out.println("Enter Discount Value : ");
                    double discount = Double.parseDouble(sc.nextLine().trim());

                    System.out.println("Enter Discount Type (flat/percent, press Enter for 'flat') : ");
                    String typeInput = sc.nextLine().trim();
                    String discountType = typeInput.isEmpty() ? "flat" : typeInput.toLowerCase();

                    System.out.println("Enter Minimum Order Amount (press Enter for 0.0) : ");
                    String minInput = sc.nextLine().trim();
                    double minAmount = minInput.isEmpty() ? 0.0 : Double.parseDouble(minInput);

                    Coupon coupon = new Coupon(code, validity, discount, discountType, minAmount);

                    System.out.println(service.addCoupon(coupon));
                }
                case 4 -> {
                    System.out.println("----- Update Coupon Details ----");
                    System.out.println("Enter Coupon ID to update : ");
                    int couponId = Integer.parseInt(sc.nextLine());

                    Coupon existing = service.getCouponById(couponId);
                    if (existing == null) {
                        System.out.println("Coupon Not Found with ID: " + couponId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Coupon Code (" + existing.getCode() + ") : ");
                    String codeInput = sc.nextLine().trim();
                    if (!codeInput.isEmpty()) {
                        existing.setCode(codeInput.toLowerCase());
                    }

                    System.out.println("Enter Validity Date (" + existing.getValidity() + ") [yyyy-MM-dd] : ");
                    String validityInput = sc.nextLine().trim();
                    if (!validityInput.isEmpty()) {
                        existing.setValidity(LocalDate.parse(validityInput));
                    }

                    System.out.println("Enter Discount Type (" + existing.getDiscountType() + ") : ");
                    String typeInput = sc.nextLine().trim();
                    if (!typeInput.isEmpty()) {
                        existing.setDiscountType(typeInput.toLowerCase());
                    }

                    System.out.println("Enter Discount Value (" + existing.getDiscount() + ") : ");
                    String discountInput = sc.nextLine().trim();
                    if (!discountInput.isEmpty()) {
                        existing.setDiscount(Double.parseDouble(discountInput));
                    }

                    System.out.println("Enter Minimum Order Amount (" + existing.getMinAmount() + ") : ");
                    String minInput = sc.nextLine().trim();
                    if (!minInput.isEmpty()) {
                        existing.setMinAmount(Double.parseDouble(minInput));
                    }

                    Coupon updated = service.updateCoupon(existing);

                    if (updated != null) {
                        System.out.println("Coupon Updated Successfully");
                    } else {
                        System.out.println("Coupon Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Coupon Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteCoupon(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Coupon Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }
}