package repositories.sql;

import interfaces.CustomerRepository;
import models.Customer;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class CustomerSQLRepository extends BaseSQLRepository implements CustomerRepository {

    @Override
    public Customer add(Customer c){
        String sql = "INSERT INTO customers(name, phone, address) VALUES (?, ?, ?)";

        int generatedId = executeInsert(sql, c.getName(), c.getPhone(), c.getAddress());

        if (generatedId != -1) {
            c.setCustomerId(generatedId);
            return c;
        }
        return null;
    }

    @Override
    public Customer getById(int id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try{
            con = getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if(rs.next()){
                return mapRowToCustomer(rs);
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            close(rs);
            close(ps);
            close(con);
        }

        return null;
    }

    @Override
    public List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "select * from customers";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try{
            con = getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                list.add(mapRowToCustomer(rs));
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            close(rs);
            close(ps);
            close(con);
        }

        return list;
    }

    @Override
    public boolean update(Customer c) {
        String sql = "UPDATE customers SET name = ?, phone = ?, address = ? WHERE id = ?";

        return executeUpdateDelete(
                sql,
                c.getName(),
                c.getPhone(),
                c.getAddress(),
                c.getCustomerId()
        );
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM customers WHERE id = ?";

        return executeUpdateDelete(sql, id);
    }

    @Override
    public void save() {}

    private Customer mapRowToCustomer(ResultSet rs) throws SQLException{
        return new Customer(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("address")
        );
    }
}
