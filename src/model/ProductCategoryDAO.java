package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductCategoryDAO {

  public List<ProductCategory> getAll() throws Exception {
    List<ProductCategory> list = new ArrayList<>();

    String sql = """
        SELECT id_product_category, product_category
        FROM product_categories
        """;

    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

      while (rs.next()) {
        ProductCategory category = new ProductCategory();
        category.setIdProductCategory(rs.getLong("id_product_category"));
        category.setProductCategory(rs.getString("product_category"));

        list.add(category);
      }
    } catch (SQLException e) {
      e.printStackTrace();
      throw e;
    }

    return list;
  }
}
