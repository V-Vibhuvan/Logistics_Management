package models;

import java.io.Serializable;

public class Route implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fromCity;
    private String toCity;
    private int distance;   // distance between cities

    public Route(String fromCity, String toCity, int distance) {
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.distance = distance;
    }

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public int getDistance() { return distance; }
    public void setDistance(int distance) { this.distance = distance; }

    @Override
    public String toString() {
        return "Route{" +
                "from='" + fromCity + '\'' +
                ", to='" + toCity + '\'' +
                ", distance=" + distance +
                '}';
    }
}
