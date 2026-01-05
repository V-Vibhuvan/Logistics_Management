package threading;

import services.DailyReportService;
import java.time.LocalTime;
import java.util.List;
import models.*;

public class DailySummaryThread implements Runnable {

    private List<Delivery> deliveries;
    private List<Customer> customers;
    private List<PackageItem> packages;

    private boolean running = true;

    public DailySummaryThread(List<Delivery> d, List<Customer> c, List<PackageItem> p) {
        this.deliveries = d;
        this.customers = c;
        this.packages = p;
    }

    @Override
    public void run() {

        while (running) {
            LocalTime now = LocalTime.now();

            if (now.getHour() == 0 && now.getMinute() == 0) {
                DailyReportService.generateReport(deliveries, customers, packages);
                System.out.println("[DailySummary] Report generated at midnight.");
            }

            try {
                Thread.sleep(60000); // check every 1 minute
            } catch (InterruptedException e) {
                System.out.println("[DailySummary] Interrupted");
            }
        }
    }

    public void stopThread() {
        running = false;
    }
}
