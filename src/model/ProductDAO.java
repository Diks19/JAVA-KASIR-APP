package model;

import java.sql.*;
import java.util.List;

import enums.Unit;

import java.util.ArrayList;

public class ProductDAO {

  public Product getProduct(String codeQuery) throws Exception {
    Product p = null;

    String sql = """
        SELECT p.id_product, p.product_code, p.product_name, p.purchase_price, p.selling_price, p.stock, p.unit,
               pc.id_product_category, pc.product_category
          FROM products p
          JOIN product_categories pc ON p.product_category_id = pc.id_product_category
          WHERE p.product_code = ?;
        """;

    try {
      Connection conn = DBConnection.getConnection();
      PreparedStatement pstmt = conn.prepareStatement(sql);
      
      pstmt.setString(1, codeQuery);
      
      ResultSet rs = pstmt.executeQuery();
      
      if (rs.next()) {
        ProductCategory pc = new ProductCategory();
        pc.setIdProductCategory(rs.getLong("id_product_category"));
        pc.setProductCategory(rs.getString("product_category"));

        p = new Product();

        p.setIdProduct(rs.getLong("id_product"));
        p.setProductCode(rs.getString("product_code"));
        p.setProductName(rs.getString("product_name"));
        p.setPurchasePrice(rs.getBigDecimal("purchase_price"));
        p.setSellingPrice(rs.getBigDecimal("selling_price"));
        p.setStock(rs.getLong("stock"));
        p.setProductCategory(pc);

        Unit unit = Unit.valueOf(rs.getString("unit"));
        p.setUnit(unit);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return p;
  }

  public List<Product> getAll() throws Exception {
    List<Product> list = new ArrayList<>();

    String sql = """
        SELECT p.id_product, p.product_code, p.product_name, p.purchase_price, p.selling_price, p.stock, p.unit,
               pc.id_product_category, pc.product_category
          FROM products p
          JOIN product_categories pc ON p.product_category_id = pc.id_product_category;
          """;

    try {
      Connection conn = DBConnection.getConnection();
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery(sql);

      while (rs.next()) {
        ProductCategory pc = new ProductCategory();
        pc.setIdProductCategory(rs.getLong("id_product_category"));
        pc.setProductCategory(rs.getString("product_category"));

        Product p = new Product();

        p.setIdProduct(rs.getLong("id_product"));
        p.setProductCode(rs.getString("product_code"));
        p.setProductName(rs.getString("product_name"));
        p.setPurchasePrice(rs.getBigDecimal("purchase_price"));
        p.setSellingPrice(rs.getBigDecimal("selling_price"));
        p.setStock(rs.getLong("stock"));
        p.setProductCategory(pc);

        Unit unit = Unit.valueOf(rs.getString("unit"));
        p.setUnit(unit);

        list.add(p);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }

    return list;
  }

  public void create(Product product) throws Exception {
    String sql = """
          INSERT INTO products (product_code, product_category_id, product_name, purchase_price, selling_price, stock, unit)
          VALUES (?, ?, ?, ?, ?, ?, ?);
        """;

    try {
      Connection conn = DBConnection.getConnection();
      PreparedStatement pstmt = conn.prepareStatement(sql);

      pstmt.setString(1, product.getProductCode().toUpperCase());
      pstmt.setLong(2, product.getProductCategory().getIdProductCategory());
      pstmt.setString(3, product.getProductName());
      pstmt.setBigDecimal(4, product.getPurchasePrice());
      pstmt.setBigDecimal(5, product.getSellingPrice());
      pstmt.setLong(6, product.getStock());
      pstmt.setString(7, product.getUnit().name());

      pstmt.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
  }

  public void update(Product product) throws Exception {
    String sql = """
          UPDATE products SET
            product_code = ?,
            product_category_id = ?,
            product_name = ?,
            purchase_price = ?,
            selling_price = ?,
            stock = ?,
            unit = ?
          WHERE id_product = ?
        """;

    try {
      Connection conn = DBConnection.getConnection();
      PreparedStatement pstmt = conn.prepareStatement(sql);

      pstmt.setString(1, product.getProductCode().toUpperCase());
      pstmt.setLong(2, product.getProductCategory().getIdProductCategory());
      pstmt.setString(3, product.getProductName());
      pstmt.setBigDecimal(4, product.getPurchasePrice());
      pstmt.setBigDecimal(5, product.getSellingPrice());
      pstmt.setLong(6, product.getStock());
      pstmt.setString(7, product.getUnit().name());
      pstmt.setLong(8, product.getIdProduct());

      pstmt.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
  }

  public void delete(long idProduct) throws Exception {
    String sql = "DELETE FROM products WHERE id_product = ?";

    try {
      Connection conn = DBConnection.getConnection();
      PreparedStatement pstmt = conn.prepareStatement(sql);

      pstmt.setLong(1, idProduct);

      int affectedRows = pstmt.executeUpdate();

      if (affectedRows == 0) {
        throw new Exception("Produk dengan ID " + idProduct + " tidak ditemukan.");
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
  }

  public List<Product> search(String searchQuery) throws Exception {
    List<Product> list = new ArrayList<>();
    String sql = """
        SELECT p.id_product, p.product_code, p.product_name, p.purchase_price, p.selling_price, p.stock, p.unit,
               pc.id_product_category, pc.product_category
          FROM products p
          JOIN product_categories pc ON p.product_category_id = pc.id_product_category
          WHERE p.product_code LIKE ? OR p.product_name LIKE ?;
          """;

    try {
      Connection conn = DBConnection.getConnection();
      PreparedStatement pstmt = conn.prepareStatement(sql);

      String keyword = "%" + searchQuery + "%";

      pstmt.setString(1, keyword);
      pstmt.setString(2, keyword);

      ResultSet rs = pstmt.executeQuery();

      while (rs.next()) {
        ProductCategory pc = new ProductCategory();
        pc.setIdProductCategory(rs.getLong("id_product_category"));
        pc.setProductCategory(rs.getString("product_category"));

        Product p = new Product();

        p.setIdProduct(rs.getLong("id_product"));
        p.setProductCode(rs.getString("product_code"));
        p.setProductName(rs.getString("product_name"));
        p.setPurchasePrice(rs.getBigDecimal("purchase_price"));
        p.setSellingPrice(rs.getBigDecimal("selling_price"));
        p.setStock(rs.getLong("stock"));
        p.setProductCategory(pc);

        Unit unit = Unit.valueOf(rs.getString("unit"));
        p.setUnit(unit);

        list.add(p);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }

    return list;
  }
}