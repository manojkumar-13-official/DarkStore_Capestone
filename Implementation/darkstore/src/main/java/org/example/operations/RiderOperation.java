package org.example.operations;

import org.example.dao.classes.RiderDaoImpl;
import org.example.entity.Rider;
import org.example.service.RiderService;

import java.util.List;
import java.util.Scanner;

public class RiderOperation {

    public static void performOperation(Scanner sc) {
        RiderService service = new RiderService(new RiderDaoImpl());
        boolean flag = true;

        while (flag) {
            System.out.println("---- Rider Operation ----");
            System.out.println("1. Display Rider By Id");
            System.out.println("2. Display All Riders");
            System.out.println("3. Add New Rider");
            System.out.println("4. Update Rider");
            System.out.println("5. Delete Rider");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Rider Id to fetch : ");
                    int riderId = Integer.parseInt(sc.nextLine());

                    Rider rider = service.getRiderById(riderId);

                    if (rider == null) {
                        System.out.println("No Rider Available");
                    } else {
                        System.out.println(rider.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Rider Records");
                    List<Rider> ridersList = service.getAllRiders();

                    if (ridersList.isEmpty()) {
                        System.out.println("No Riders Available");
                    } else {
                        for (Rider rider : ridersList) {
                            System.out.println(rider.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Rider Details");

                    System.out.println("Enter Dark Store Id : ");
                    int darkStoreId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Rider First Name : ");
                    String firstName = sc.nextLine();

                    System.out.println("Enter Rider Last Name : ");
                    String lastName = sc.nextLine();

                    System.out.println("Enter Rider Phone Number : ");
                    String phone = sc.nextLine();

                    System.out.println("Enter Rider Status (press Enter for 'available') : ");
                    String statusInput = sc.nextLine().trim();
                    String status = statusInput.isEmpty() ? "available" : statusInput.toLowerCase();

                    System.out.println("Enter Vehicle Type : ");
                    String vehicleType = sc.nextLine().trim().toLowerCase();

                    Rider rider = new Rider(darkStoreId, firstName, lastName, phone, status, vehicleType);

                    System.out.println(service.addRider(rider));
                }
                case 4 -> {
                    System.out.println("Enter Rider ID to update : ");
                    int riderId = Integer.parseInt(sc.nextLine());

                    Rider existing = service.getRiderById(riderId);
                    if (existing == null) {
                        System.out.println("Rider Not Found with ID: " + riderId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Dark Store Id (" + existing.getDarkStoreId() + ") : ");
                    String storeInput = sc.nextLine().trim();
                    if (!storeInput.isEmpty()) {
                        existing.setDarkStoreId(Integer.parseInt(storeInput));
                    }

                    System.out.println("Enter First Name (" + existing.getFirstname() + ") : ");
                    String firstName = sc.nextLine().trim();
                    if (!firstName.isEmpty()) {
                        existing.setFirstname(firstName);
                    }

                    System.out.println("Enter Last Name (" + existing.getLastname() + ") : ");
                    String lastName = sc.nextLine().trim();
                    if (!lastName.isEmpty()) {
                        existing.setLastname(lastName);
                    }

                    System.out.println("Enter Phone (" + existing.getPhone() + ") : ");
                    String phone = sc.nextLine().trim();
                    if (!phone.isEmpty()) {
                        existing.setPhone(phone);
                    }

                    System.out.println("Enter Rider Status (" + existing.getStatus() + ") : ");
                    String status = sc.nextLine().trim();
                    if (!status.isEmpty()) {
                        existing.setStatus(status.toLowerCase());
                    }

                    System.out.println("Enter Vehicle Type (" + existing.getVehicleType() + ") : ");
                    String vehicleType = sc.nextLine().trim();
                    if (!vehicleType.isEmpty()) {
                        existing.setVehicleType(vehicleType.toLowerCase());
                    }

                    Rider updated = service.updateRider(existing);

                    if (updated != null) {
                        System.out.println("Rider Updated Successfully");
                    } else {
                        System.out.println("Rider Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Rider Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteRider(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Rider Operation");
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