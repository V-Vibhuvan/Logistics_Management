package threading;

import interfaces.CustomerRepository;
import interfaces.DriverRepository;
import interfaces.PackageRepository;
import interfaces.DeliveryRepository;
import interfaces.RouteRepository;

public class AutoSaveThread implements Runnable {

    private boolean running = true;

    private CustomerRepository customerRepo;
    private DriverRepository driverRepo;
    private PackageRepository packageRepo;
    private DeliveryRepository deliveryRepo;
    private RouteRepository routeRepo;

    public AutoSaveThread(CustomerRepository c, DriverRepository d,
                          PackageRepository p, DeliveryRepository del,
                          RouteRepository r) {
        this.customerRepo = c;
        this.driverRepo = d;
        this.packageRepo = p;
        this.deliveryRepo = del;
        this.routeRepo = r;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(5000);  // auto save every 5 seconds

                customerRepo.save();
                driverRepo.save();
                packageRepo.save();
                deliveryRepo.save();
                routeRepo.save();

                //System.out.println("[AutoSave] Data saved automatically.");
            }
            catch (InterruptedException e) {
                System.out.println("[AutoSave] Interrupted");
            }
        }
    }

    public void stopThread() {
        running = false;
    }
}
