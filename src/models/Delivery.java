package models;

import models.enums.DeliveryStatus;
import java.io.Serializable;

public class Delivery implements Serializable {

    private static final long serialVersionUID = 1L;

    private int deliveryId;
    private int packageId;
    private int driverId;
    private String sourceCity;
    private String destinationCity;
    private DeliveryStatus status;
    private int distance;
    private String routePath;

    public Delivery(int deliveryId, int packageId, int driverId,
                    String sourceCity, String destinationCity,
                    DeliveryStatus status, int distance, String routePath) {

        this.deliveryId = deliveryId;
        this.packageId = packageId;
        this.driverId = driverId;
        this.sourceCity = sourceCity;
        this.destinationCity = destinationCity;
        this.status = status;
        this.distance = distance;
        this.routePath = routePath;
    }

    public int getDeliveryId() { return deliveryId; }
    public void setDeliveryId(int deliveryId) { this.deliveryId = deliveryId; }

    public int getPackageId() { return packageId; }
    public void setPackageId(int packageId) { this.packageId = packageId; }

    public int getDriverId() { return driverId; }
    public void setDriverId(int driverId) { this.driverId = driverId; }

    public String getSourceCity() { return sourceCity; }
    public void setSourceCity(String sourceCity) { this.sourceCity = sourceCity; }

    public String getDestinationCity() { return destinationCity; }
    public void setDestinationCity(String destinationCity) { this.destinationCity = destinationCity; }

    public DeliveryStatus getStatus() { return status; }
    public void setStatus(DeliveryStatus status) { this.status = status; }

    public int getDistance() { return distance; }
    public void setDistance(int distance) { this.distance = distance; }

    public String getRoutePath() { return routePath; }
    public void setRoutePath(String routePath) { this.routePath = routePath; }

    @Override
    public String toString() {
        return "Delivery{" +
                "deliveryId=" + deliveryId +
                ", packageId=" + packageId +
                ", driverId=" + driverId +
                ", sourceCity='" + sourceCity + '\'' +
                ", destinationCity='" + destinationCity + '\'' +
                ", distance=" + distance +
                ", routePath='" + routePath + '\'' +
                ", status=" + status +
                '}';
    }
}
