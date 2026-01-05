package threading;

import models.Delivery;
import models.enums.DeliveryStatus;
import utils.LogWriter;

import java.util.List;

public class DeliveryTrackerThread implements Runnable {

    private List<Delivery> deliveries;
    private boolean running = true;

    public DeliveryTrackerThread(List<Delivery> deliveries) {
        this.deliveries = deliveries;
    }

    @Override
    public void run() {

        while (running) {

            for (Delivery d : deliveries) {

                switch (d.getStatus().name().toUpperCase()) {

                    case "CREATED":
                        d.setStatus(DeliveryStatus.valueOf("IN_TRANSIT"));
                        LogWriter.write("Delivery " + d.getDeliveryId() + " moved to IN_TRANSIT");
                        break;

                    case "IN_TRANSIT":
                        d.setStatus(DeliveryStatus.valueOf("OUT_FOR_DELIVERY"));
                        LogWriter.write("Delivery " + d.getDeliveryId() + " moved to OUT_FOR_DELIVERY");
                        break;

                    case "OUT_FOR_DELIVERY":
                        d.setStatus(DeliveryStatus.valueOf("COMPLETED"));
                        LogWriter.write("Delivery " + d.getDeliveryId() + " COMPLETED");
                        break;
                }
            }

            try {
                Thread.sleep(7000);  // update every 7 seconds
            } catch (InterruptedException e) {
                System.out.println("[DeliveryTracker] Interrupted");
            }
        }
    }

    public void stopThread() {
        running = false;
    }
}
