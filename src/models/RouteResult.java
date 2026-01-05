package models;

public class RouteResult {
    private int distance;
    private String path;

    public RouteResult(int distance,String path){
        this.distance = distance;
        this.path = path;
    }

    public int getDistance(){
        return distance;
    }

    public String getPath(){
        return path;
    }
}
