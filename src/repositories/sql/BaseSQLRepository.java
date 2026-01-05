package repositories.sql;

import utils.DBConnection;
import java.sql.*;

public abstract class BaseSQLRepository {

    protected Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    protected void close(AutoCloseable ac) {
        if (ac != null) {
            try {
                ac.close();
            } catch (Exception ignored) {}
        }
    }

    protected int executeInsert(String sql, Object... params) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = getConnection();
            ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            setParams(ps, params);
            ps.executeUpdate();

            rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(rs);
            close(ps);
            close(con);
        }
        return -1;
    }

    protected boolean executeUpdateDelete(String sql, Object... params) {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = getConnection();
            ps = con.prepareStatement(sql);

            setParams(ps, params);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(ps);
            close(con);
        }
        return false;
    }

    protected ResultSet executeQuery(Connection con, PreparedStatement ps, String sql, Object... params)
            throws SQLException {

        ps = con.prepareStatement(sql);
        setParams(ps, params);
        return ps.executeQuery();
    }

    private void setParams(PreparedStatement ps, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }
}
