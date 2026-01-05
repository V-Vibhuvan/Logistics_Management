package models;

import models.enums.PackageStatus;

import java.io.Serializable;

public class PackageItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private int packageId;
    private int customerId;
    private double weight;
    private PackageStatus status;

    // ✅ ENUM-BASED CONSTRUCTOR
    public PackageItem(int packageId,
                       PackageStatus status,
                       double weight,
                       int customerId) {
        this.packageId = packageId;
        this.status = status;
        this.weight = weight;
        this.customerId = customerId;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public PackageStatus getStatus() {
        return status;
    }

    // ✅ ENUM-BASED SETTER
    public void setStatus(PackageStatus status) {
        this.status = status;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return "PackageItem{" +
                "packageId=" + packageId +
                ", customerId=" + customerId +
                ", weight=" + weight +
                ", status=" + status +
                '}';
    }
}
