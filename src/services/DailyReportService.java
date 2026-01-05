package services;

import models.Customer;
import models.Delivery;
import models.PackageItem;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class DailyReportService {

    public static void generateReport(List<Delivery> deliveries,
                                      List<Customer> customers,
                                      List<PackageItem> packages) {

        String fileName = "summary-" + LocalDate.now() + ".txt";

        int totalDeliveries = deliveries.size();
        int completed = 0;
        int pending = 0;

        for (Delivery d : deliveries) {
            if (d.getStatus().equals("COMPLETED"))
                completed++;
            else
                pending++;
        }

        // Today’s new customers / packages (based on created date if you add later)
        // For now, simple count
        int newCustomers = customers.size();
        int newPackages = packages.size();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            bw.write("DAILY SUMMARY REPORT - " + LocalDate.now());
            bw.newLine();
            bw.newLine();

            bw.write("Total Deliveries: " + totalDeliveries);
            bw.newLine();

            bw.write("Completed Deliveries: " + completed);
            bw.newLine();

            bw.write("Pending Deliveries: " + pending);
            bw.newLine();
            bw.newLine();

            bw.write("Total Customers: " + newCustomers);
            bw.newLine();

            bw.write("Total Packages: " + newPackages);
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error writing summary report: " + e.getMessage());
        }
    }
}
