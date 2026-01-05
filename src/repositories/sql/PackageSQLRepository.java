package repositories.sql;

import interfaces.PackageRepository;
import models.PackageItem;
import models.enums.PackageStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PackageSQLRepository extends BaseSQLRepository implements PackageRepository {

    @Override
    public PackageItem add(PackageItem p) {

        String sql = """
            INSERT INTO packages(status, weight, customer_id)
            VALUES (?, ?, ?)
        """;

        int generatedId = executeInsert(
                sql,
                p.getStatus().name(),   // ✅ ENUM → STRING (DB boundary)
                p.getWeight(),
                p.getCustomerId()
        );

        if (generatedId != -1) {
            // ✅ ENUM stays ENUM
            return new PackageItem(
                    generatedId,
                    p.getStatus(),
                    p.getWeight(),
                    p.getCustomerId()
            );
        }

        return null;
    }

    @Override
    public PackageItem getById(int id) {

        String sql = "SELECT * FROM packages WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToPackage(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<PackageItem> getAll() {

        String sql = "SELECT * FROM packages";
        List<PackageItem> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToPackage(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean update(PackageItem p) {

        String sql = """
            UPDATE packages
            SET status = ?, weight = ?, customer_id = ?
            WHERE id = ?
        """;

        return executeUpdateDelete(
                sql,
                p.getStatus().name(),   // ✅ ENUM → STRING
                p.getWeight(),
                p.getCustomerId(),
                p.getPackageId()
        );
    }

    @Override
    public boolean delete(int id) {

        String sql = "DELETE FROM packages WHERE id = ?";

        return executeUpdateDelete(sql, id);
    }

    @Override
    public void save() {
        // NO-OP for SQL repository
    }

    private PackageItem mapRowToPackage(ResultSet rs) throws SQLException {

        String statusStr = rs.getString("status");

        PackageStatus status = PackageStatus.valueOf(
                statusStr.trim().toUpperCase()
        );

        return new PackageItem(
                rs.getInt("id"),
                status,                // ✅ ENUM
                rs.getDouble("weight"),
                rs.getInt("customer_id")
        );
    }
}
