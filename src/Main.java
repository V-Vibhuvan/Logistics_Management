import models.Customer;
import models.Delivery;
import models.PackageItem;
import models.enums.PackageStatus;
import repositories.sql.*;
import services.*;
import models.enums.DeliveryStatus;
import utils.InputHelper;
import threading.*;

import java.util.List;


public class Main {

    private static CustomerService customerService;
    private static DriverService driverService;
    private static PackageService packageService;
    private static RouteService routeService;
    private static DeliveryService deliveryService;

    public static void main(String[] args) {

        CustomerSQLRepository customerRepo = new CustomerSQLRepository();
        DriverSQLRepository driverRepo = new DriverSQLRepository();
        PackageSQLRepository packageRepo = new PackageSQLRepository();
        RouteSQLRepository  routeRepo = new RouteSQLRepository();
        DeliverySQLRepository deliveryRepo = new DeliverySQLRepository(
                packageRepo, driverRepo, routeRepo
        );;


        customerService = new CustomerService(customerRepo);
        driverService = new DriverService(driverRepo);
        packageService = new PackageService(packageRepo);
        routeService = new RouteService(routeRepo);
        deliveryService = new DeliveryService(
                deliveryRepo, driverRepo, packageRepo, routeRepo
        );

        // ---------- FETCH LIVE DATA LISTS ----------
        List<Delivery> deliveryList = deliveryService.getAllDeliveries();
        List<Customer> customerList = customerService.getAllCustomers();
        List<PackageItem> packageList = packageService.getAllPackages();

// ---------- AUTOSAVE THREAD ----------
        AutoSaveThread autoSaveTask =
                new AutoSaveThread(
                        customerRepo,
                        driverRepo,
                        packageRepo,
                        deliveryRepo,
                        routeRepo
                );

        Thread autoSaveThread = new Thread(autoSaveTask);
        autoSaveThread.start();

// ---------- DELIVERY TRACKER THREAD ----------
        DeliveryTrackerThread trackerTask =
                new DeliveryTrackerThread(deliveryList);

        Thread trackerThread = new Thread(trackerTask);
        trackerThread.start();

// ---------- DAILY SUMMARY THREAD ----------
        DailySummaryThread summaryTask =
                new DailySummaryThread(
                        deliveryList,
                        customerList,
                        packageList
                );

        Thread summaryThread = new Thread(summaryTask);
        summaryThread.start();

        System.out.println("Background threads started successfully...");



        while (true) {
            System.out.println("\n===== LOGISTICS MANAGEMENT SYSTEM =====");
            System.out.println("1. Customer Operations");
            System.out.println("2. Driver Operations");
            System.out.println("3. Package Operations");
            System.out.println("4. Route Operations");
            System.out.println("5. Delivery Operations");
            System.out.println("0. Exit");

            int choice = InputHelper.readInt("Choice: ");

            switch (choice) {
                case 1 -> customerMenu();
                case 2 -> driverMenu();
                case 3 -> packageMenu();
                case 4 -> routeMenu();
                case 5 -> deliveryMenu();
                case 0 -> {
                    System.out.println("System exited.");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ---------------- INIT ----------------

    private static void initServices() {

        ;
    }


    // ---------------- CUSTOMER ----------------

    private static void customerMenu() {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("0. Back");

            int ch = InputHelper.readInt("Choice: ");

            try {
                switch (ch) {

                    // -------- ADD --------
                    case 1 -> {
                        String name = InputHelper.readString("Name: ");
                        String phone = InputHelper.readString("Phone: ");
                        String address = InputHelper.readString("Address: ");

                        customerService.addCustomer(name, phone, address);
                        System.out.println("Customer added successfully.");
                    }

                    // -------- VIEW --------
                    case 2 ->
                            customerService.getAllCustomers()
                                    .forEach(System.out::println);

                    // -------- UPDATE --------
                    case 3 -> {
                        int id = InputHelper.readInt("Customer ID: ");
                        String name = InputHelper.readString("New Name: ");
                        String phone = InputHelper.readString("New Phone: ");
                        String address = InputHelper.readString("New Address: ");

                        customerService.updateCustomer(id, name, phone, address);
                        System.out.println("Customer updated successfully.");
                    }

                    // -------- DELETE --------
                    case 4 -> {
                        int id = InputHelper.readInt("Customer ID: ");
                        customerService.deleteCustomer(id);
                        System.out.println("Customer deleted successfully.");
                    }

                    case 0 -> {
                        return;
                    }

                    default -> System.out.println("Invalid choice.");
                }
            }
            catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    // ---------------- DRIVER ----------------

    private static void driverMenu() {
        while (true) {
            System.out.println("\n--- DRIVER MENU ---");
            System.out.println("1. Add Driver");
            System.out.println("2. View All Drivers");
            System.out.println("3. Update Driver");
            System.out.println("4. Delete Driver");
            System.out.println("0. Back");

            int ch = InputHelper.readInt("Choice: ");

            try {
                switch (ch) {
                    case 1 -> {
                        String name = InputHelper.readString("Name: ");
                        String phone = InputHelper.readString("Phone: ");
                        String license = InputHelper.readString("License No: ");

                        driverService.addDriver(name, phone, license);
                        System.out.println("Driver added successfully.");
                    }

                    case 2 ->
                            driverService.getAllDrivers()
                                    .forEach(System.out::println);

                    case 3 -> {
                        int id = InputHelper.readInt("Driver ID: ");
                        String name = InputHelper.readString("New Name: ");
                        String phone = InputHelper.readString("New Phone: ");
                        String license = InputHelper.readString("New License No: ");

                        driverService.updateDriver(id, name, phone, license);
                        System.out.println("Driver updated successfully.");
                    }

                    case 4 -> {
                        int id = InputHelper.readInt("Driver ID: ");
                        driverService.deleteDriver(id);
                        System.out.println("Driver deleted successfully.");
                    }

                    case 0 -> {
                        return;
                    }

                    default -> System.out.println("Invalid choice.");
                }
            }
            catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    // ---------------- PACKAGE ----------------

    private static void packageMenu() {
        while (true) {
            System.out.println("\n--- PACKAGE MENU ---");
            System.out.println("1. Add Package");
            System.out.println("2. View All Packages");
            System.out.println("3. Update Package");
            System.out.println("4. Delete Package");
            System.out.println("0. Back");

            int ch = InputHelper.readInt("Choice: ");

            try {
                switch (ch) {

                    // -------- ADD --------
                    case 1 -> {
                        int customerId = InputHelper.readInt("Customer ID: ");
                        double weight = InputHelper.readDouble("Weight: ");

                        PackageStatus status = readPackageStatus(); // ✅ FIX

                        packageService.addPackage(customerId, weight, status);
                        System.out.println("✅ Package added successfully.");
                    }

                    // -------- VIEW --------
                    case 2 ->
                            packageService.getAllPackages()
                                    .forEach(System.out::println);

                    // -------- UPDATE --------
                    case 3 -> {
                        int id = InputHelper.readInt("Package ID: ");
                        int customerId = InputHelper.readInt("Customer ID: ");
                        double weight = InputHelper.readDouble("New Weight: ");

                        PackageStatus status = readPackageStatus(); // ✅ FIX

                        packageService.updatePackage(id, customerId, weight, status);
                        System.out.println("✅ Package updated successfully.");
                    }

                    // -------- DELETE --------
                    case 4 -> {
                        int id = InputHelper.readInt("Package ID: ");
                        packageService.deletePackage(id);
                        System.out.println("✅ Package deleted successfully.");
                    }

                    case 0 -> {
                        return;
                    }

                    default -> System.out.println("❌ Invalid choice.");
                }
            }
            catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }




    // ---------------- ROUTE ----------------

    private static void routeMenu() {
        while (true) {
            System.out.println("\n--- ROUTE MENU ---");
            System.out.println("1. Add");
            System.out.println("2. View All");
            System.out.println("3. Update Distance");
            System.out.println("4. Delete");
            System.out.println("0. Back");

            int ch = InputHelper.readInt("Choice: ");

            switch (ch) {
                case 1 -> {
                    String from = InputHelper.readString("From City: ");
                    String to = InputHelper.readString("To City: ");
                    int d = InputHelper.readInt("Distance: ");
                    routeService.addRoute(from, to, d);
                }
                case 2 -> routeService.getAllRoutes().forEach(System.out::println);
                case 3 -> {
                    String from = InputHelper.readString("From City: ");
                    String to = InputHelper.readString("To City: ");
                    int d = InputHelper.readInt("New Distance: ");
                    routeService.updateRoute(from, to, d);
                }
                case 4 -> {
                    String from = InputHelper.readString("From City: ");
                    String to = InputHelper.readString("To City: ");
                    routeService.deleteRoute(from, to);
                }
                case 0 -> { return; }
            }
        }
    }

    // ---------------- DELIVERY ----------------

    private static void deliveryMenu() {
        while (true) {
            System.out.println("\n--- DELIVERY MENU ---");
            System.out.println("1. Create Delivery");
            System.out.println("2. View All Deliveries");
            System.out.println("3. Update Delivery");
            System.out.println("4. Delete Delivery");
            System.out.println("0. Back");

            int ch = InputHelper.readInt("Choice: ");

            try {
                switch (ch) {

                    // -------- CREATE --------
                    case 1 -> {
                        int packageId = InputHelper.readInt("Package ID: ");
                        int driverId = InputHelper.readInt("Driver ID: ");
                        String src = InputHelper.readString("Source City: ");
                        String dst = InputHelper.readString("Destination City: ");
                        DeliveryStatus status = readDeliveryStatus();

                        deliveryService.createDelivery(
                                packageId,
                                driverId,
                                src,
                                dst,
                                status
                        );

                        System.out.println("Delivery created successfully.");
                    }

                    // -------- VIEW --------
                    case 2 ->
                            deliveryService.getAllDeliveries()
                                    .forEach(System.out::println);

                    // -------- UPDATE --------
                    case 3 -> {
                        int id = InputHelper.readInt("Delivery ID: ");
                        int packageId = InputHelper.readInt("New Package ID: ");
                        int driverId = InputHelper.readInt("New Driver ID: ");
                        String src = InputHelper.readString("New Source City: ");
                        String dst = InputHelper.readString("New Destination City: ");

                        DeliveryStatus status = readDeliveryStatus();

                        deliveryService.updateDelivery(
                                id,
                                packageId,
                                driverId,
                                src,
                                dst,
                                status
                        );

                        System.out.println("Delivery updated successfully.");
                    }

                    // -------- DELETE --------
                    case 4 -> {
                        int id = InputHelper.readInt("Delivery ID: ");
                        deliveryService.deleteDelivery(id);
                        System.out.println("Delivery deleted successfully.");
                    }

                    case 0 -> {
                        return;
                    }

                    default -> System.out.println("Invalid choice.");
                }
            }
            catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    // ---------------- STATUS VALIDATION ----------------

    private static DeliveryStatus readDeliveryStatus() {
        while (true) {
            try {
                String s = InputHelper.readString(
                        "Status (CREATED, IN_TRANSIT, DELIVERED): "
                );
                return DeliveryStatus.valueOf(s.toUpperCase());
            } catch (Exception e) {
                System.out.println("Invalid delivery status.");
            }
        }
    }

    private static PackageStatus readPackageStatus() {
        while (true) {
            try {
                String s = InputHelper.readString(
                        "Status (PENDING, PACKED,SHIPPED,DELIVERED): "
                );
                return PackageStatus.valueOf(s.toUpperCase());
            } catch (Exception e) {
                System.out.println("Invalid package status.");
            }
        }

    }

}
