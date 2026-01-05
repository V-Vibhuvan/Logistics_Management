package interfaces;

import models.Route;
import java.util.List;

public interface RouteRepository {

    Route add(Route r);
    Route getByCities(String fromCity, String toCity);
    List<Route> getAll();
    boolean update(Route r);
    boolean delete(String fromCity, String toCity);
    void save();
}
