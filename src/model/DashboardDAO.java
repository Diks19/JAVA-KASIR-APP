package model;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardDAO {

  public BigDecimal getTodayRevenue() throws Exception {
    String sql = """
        SELECT SUM(total_amount)
        FROM transactions
        WHERE DATE(transaction_date) = CURDATE()
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

      if (rs.next()) {
        BigDecimal total = rs.getBigDecimal(1);
        return (total == null) ? BigDecimal.ZERO : total;
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return BigDecimal.ZERO;
  }

  public int getTodayTransactionCount() throws Exception {
    String sql = """
        SELECT COUNT(*)
        FROM transactions
        WHERE DATE(transaction_date) = CURDATE()
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

      if (rs.next()) {
        return rs.getInt(1);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return 0;
  }

  public List<Product> getLowStockProducts(int limit) throws Exception {
    List<Product> list = new ArrayList<>();

    String sql = """
        SELECT id_product, product_code, product_name, stock
        FROM products
        WHERE stock <= ?
        ORDER BY stock ASC
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setInt(1, limit);
      ResultSet rs = pstmt.executeQuery();

      while (rs.next()) {
        Product product = new Product();
        product.setIdProduct(rs.getLong("id_product"));
        product.setProductCode(rs.getString("product_code"));
        product.setProductName(rs.getString("product_name"));
        product.setStock(rs.getLong("stock"));

        list.add(product);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return list;
  }
}
