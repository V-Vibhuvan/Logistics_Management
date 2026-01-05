package models;

public class Driver extends Person {
    private static final long serialVersionUID = 1L;

    private int driverId;
    private String licenseNo;

    public Driver(int driverId, String name, String phone, String licenseNo) {
        super(name, phone);
        this.driverId = driverId;
        this.licenseNo = licenseNo;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "driverId=" + driverId +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", licenseNo='" + licenseNo + '\'' +
                '}';
    }
}
