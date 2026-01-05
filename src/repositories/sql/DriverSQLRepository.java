package repositories.sql;

import interfaces.DriverRepository;
import models.Driver;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DriverSQLRepository extends BaseSQLRepository implements DriverRepository {

    @Override
    public Driver add(Driver d) {

        String sql = "INSERT INTO drivers(name, phone, license_no) VALUES (?, ?, ?)";

        int generatedId = executeInsert(
                sql,
                d.getName(),
                d.getPhone(),
                d.getLicenseNo()
        );

        if (generatedId != -1) {
            return new Driver(
                    generatedId,
                    d.getName(),
                    d.getPhone(),
                    d.getLicenseNo()
            );
        }
        return null;
    }

    @Override
    public Driver getById(int id) {

        String sql = "SELECT * FROM drivers WHERE id = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                return mapRowToDriver(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }

        return null;
    }

    @Override
    public List<Driver> getAll() {

        String sql = "SELECT * FROM drivers";
        List<Driver> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRowToDriver(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }

        return list;
    }

    @Override
    public boolean update(Driver d) {

        String sql = "UPDATE drivers SET name = ?, phone = ?, license_no = ? WHERE id = ?";

        return executeUpdateDelete(
                sql,
                d.getName(),
                d.getPhone(),
                d.getLicenseNo(),
                d.getDriverId()
        );
    }

    @Override
    public boolean delete(int id) {

        String sql = "DELETE FROM drivers WHERE id = ?";

        return executeUpdateDelete(sql, id);
    }

    @Override
    public void save() {
    }

    private Driver mapRowToDriver(ResultSet rs) throws SQLException {

        return new Driver(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("license_no")
        );
    }
}
