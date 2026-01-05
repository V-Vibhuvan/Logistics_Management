package interfaces;

import models.PackageItem;
import java.util.List;

public interface PackageRepository {

    PackageItem add(PackageItem p);;
    PackageItem getById(int id);
    List<PackageItem> getAll();
    boolean update(PackageItem p);
    boolean delete(int id);
    void save();
}
