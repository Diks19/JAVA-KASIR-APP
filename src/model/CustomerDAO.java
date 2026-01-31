package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

  public List<Customer> getAllCustomers() throws Exception {
    List<Customer> list = new ArrayList<>();

    String sql = """
        SELECT id_customer, name, phone, address
        FROM customers
        """;

    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

      while (rs.next()) {
        Customer customer = new Customer();
        customer.setIdCustomer(rs.getInt("id_customer"));
        customer.setName(rs.getString("name"));
        customer.setPhone(rs.getString("phone"));
        customer.setAddress(rs.getString("address"));

        list.add(customer);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return list;
  }

  public void addCustomer(String name, String phone) throws Exception {
    String sql = """
        INSERT INTO customers (name, phone, address)
        VALUES (?, ?, '-')
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, name);
      pstmt.setString(2, phone);
      pstmt.executeUpdate();

    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
  }
}