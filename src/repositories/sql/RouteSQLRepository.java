package repositories.sql;

import interfaces.RouteRepository;
import models.Route;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RouteSQLRepository extends BaseSQLRepository implements RouteRepository {

    @Override
    public Route add(Route r) {

        String sql = """
            INSERT INTO routes(from_city, to_city, distance)
            VALUES (?, ?, ?)
        """;

        int generatedId = executeInsert(
                sql,
                r.getFromCity(),
                r.getToCity(),
                r.getDistance()
        );

        if (generatedId != -1) {
            return new Route(
                    r.getFromCity(),
                    r.getToCity(),
                    r.getDistance()
            );
        }
        return null;
    }

    @Override
    public Route getByCities(String fromCity, String toCity) {

        String sql = "SELECT * FROM routes WHERE from_city = ? AND to_city = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, fromCity);
            ps.setString(2, toCity);

            rs = ps.executeQuery();

            if (rs.next()) {
                return mapRowToRoute(rs);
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
    public List<Route> getAll() {

        String sql = "SELECT * FROM routes";
        List<Route> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRowToRoute(rs));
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
    public boolean update(Route r) {

        String sql = """
            UPDATE routes
            SET distance = ?
            WHERE from_city = ? AND to_city = ?
        """;

        return executeUpdateDelete(
                sql,
                r.getDistance(),
                r.getFromCity(),
                r.getToCity()
        );
    }

    @Override
    public boolean delete(String fromCity, String toCity) {

        String sql = "DELETE FROM routes WHERE from_city = ? AND to_city = ?";

        return executeUpdateDelete(sql, fromCity, toCity);
    }

    @Override
    public void save() {

    }

    private Route mapRowToRoute(ResultSet rs) throws SQLException {

        return new Route(
                rs.getString("from_city"),
                rs.getString("to_city"),
                rs.getInt("distance")
        );
    }
}
