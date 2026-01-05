package repositories.sql;

import interfaces.DeliveryRepository;
import models.Delivery;
import models.enums.DeliveryStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliverySQLRepository extends BaseSQLRepository
        implements DeliveryRepository {

    public DeliverySQLRepository(PackageSQLRepository packageRepo, DriverSQLRepository driverRepo, RouteSQLRepository routeRepo) {
        super();
    }

    @Override
    public Delivery add(Delivery d) {

        String sql = """
            INSERT INTO deliveries
            (package_id, driver_id, source_city, destination_city, status, distance, route_path)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        int generatedId = executeInsert(
                sql,
                d.getPackageId(),
                d.getDriverId(),
                d.getSourceCity(),
                d.getDestinationCity(),
                d.getStatus().name(),
                d.getDistance(),
                d.getRoutePath()
        );

        if (generatedId != -1) {
            return new Delivery(
                    generatedId,
                    d.getPackageId(),
                    d.getDriverId(),
                    d.getSourceCity(),
                    d.getDestinationCity(),
                    d.getStatus(),
                    d.getDistance(),
                    d.getRoutePath()
            );
        }
        return null;
    }

    @Override
    public Delivery getById(int id) {

        String sql = "SELECT * FROM deliveries WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRowToDelivery(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Delivery> getAll() {

        String sql = "SELECT * FROM deliveries";
        List<Delivery> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToDelivery(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean update(Delivery d) {

        String sql = """
            UPDATE deliveries
            SET package_id = ?, driver_id = ?, source_city = ?, destination_city = ?,
                status = ?, distance = ?, route_path = ?
            WHERE id = ?
        """;

        return executeUpdateDelete(
                sql,
                d.getPackageId(),
                d.getDriverId(),
                d.getSourceCity(),
                d.getDestinationCity(),
                d.getStatus().name(),
                d.getDistance(),
                d.getRoutePath(),
                d.getDeliveryId()
        );
    }

    @Override
    public boolean delete(int id) {

        String sql = "DELETE FROM deliveries WHERE id = ?";
        return executeUpdateDelete(sql, id);
    }

    @Override
    public void save() {
        // Not needed for SQL repository
    }

    private Delivery mapRowToDelivery(ResultSet rs) throws SQLException {

        return new Delivery(
                rs.getInt("id"),
                rs.getInt("package_id"),
                rs.getInt("driver_id"),
                rs.getString("source_city"),
                rs.getString("destination_city"),
                DeliveryStatus.valueOf(rs.getString("status")),
                rs.getInt("distance"),
                rs.getString("route_path")
        );
    }
}
