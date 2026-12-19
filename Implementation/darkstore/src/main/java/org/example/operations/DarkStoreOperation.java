package org.example.operations;

import org.example.dao.classes.DarkStoreDaoImpl;
import org.example.dao.interfaces.DarkStoreDao;
import org.example.entity.DarkStore;

import java.util.List;
import java.util.Scanner;

public class DarkStoreOperation {

    public static void performOperation(Scanner sc) {
        DarkStoreDao service = new DarkStoreDaoImpl();
        boolean flag = true;

        while (flag) {
            System.out.println("---- Dark Store Operation ----");
            System.out.println("1. Display Dark Store By Id");
            System.out.println("2. Display All Dark Stores");
            System.out.println("3. Add New Dark Store");
            System.out.println("4. Update Dark Store");
            System.out.println("5. Delete Dark Store");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Dark Store Id to fetch : ");
                    int darkStoreId = Integer.parseInt(sc.nextLine());

                    DarkStore darkStore = service.getDarkStoreById(darkStoreId);

                    if (darkStore == null) {
                        System.out.println("No Dark Store Available");
                    } else {
                        System.out.println(darkStore.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Dark Store Records");
                    List<DarkStore> darkStoresList = service.getAllDarkStore();

                    if (darkStoresList.isEmpty()) {
                        System.out.println("No Dark Stores Available");
                    } else {
                        for (DarkStore darkStore : darkStoresList) {
                            System.out.println(darkStore.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Dark Store Details");

                    System.out.println("Enter Dark Store Name : ");
                    String name = sc.nextLine().trim();

                    System.out.println("Enter Dark Store Address : ");
                    String address = sc.nextLine().trim();

                    System.out.println("Enter Dark Store Pincode : ");
                    String pincode = sc.nextLine().trim();

                    System.out.println("Enter Dark Store Phone Number : ");
                    String phone = sc.nextLine().trim();

                    System.out.println("Enter Dark Store Status (open/closed, press Enter for 'open') : ");
                    String statusInput = sc.nextLine().trim();
                    String status = statusInput.isEmpty() ? "open" : statusInput.toLowerCase();

                    DarkStore darkStore = new DarkStore(name, address, pincode, phone, status);

                    System.out.println(service.addDarkStore(darkStore));
                }
                case 4 -> {
                    System.out.println("Enter Dark Store ID to update : ");
                    int darkStoreId = Integer.parseInt(sc.nextLine());

                    DarkStore existing = service.getDarkStoreById(darkStoreId);
                    if (existing == null) {
                        System.out.println("Dark Store Not Found with ID: " + darkStoreId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Dark Store Name (" + existing.getName() + ") : ");
                    String nameInput = sc.nextLine().trim();
                    if (!nameInput.isEmpty()) {
                        existing.setName(nameInput);
                    }

                    System.out.println("Enter Dark Store Address (" + existing.getAddress() + ") : ");
                    String addressInput = sc.nextLine().trim();
                    if (!addressInput.isEmpty()) {
                        existing.setAddress(addressInput);
                    }

                    System.out.println("Enter Dark Store Pincode (" + existing.getPincode() + ") : ");
                    String pincodeInput = sc.nextLine().trim();
                    if (!pincodeInput.isEmpty()) {
                        existing.setPincode(pincodeInput);
                    }

                    System.out.println("Enter Dark Store Phone (" + existing.getPhone() + ") : ");
                    String phoneInput = sc.nextLine().trim();
                    if (!phoneInput.isEmpty()) {
                        existing.setPhone(phoneInput);
                    }

                    System.out.println("Enter Dark Store Status (" + existing.getStatus() + ") : ");
                    String statusInput = sc.nextLine().trim();
                    if (!statusInput.isEmpty()) {
                        existing.setStatus(statusInput.toLowerCase());
                    }

                    DarkStore updated = service.updateDarkStore(existing);

                    if (updated != null) {
                        System.out.println("Dark Store Updated Successfully");
                    } else {
                        System.out.println("Dark Store Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Dark Store Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteDarkStore(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Dark Store Operation");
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