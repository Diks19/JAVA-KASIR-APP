package model;

import java.sql.*;

public class RestockDAO {

  public void addStock(long idProduct, int qty, String note) throws Exception {
    Connection conn = null;
    PreparedStatement pstmtUpdate = null;
    PreparedStatement pstmtLog = null;

    String sqlUpdate = """
        UPDATE products
        SET stock = stock + ?
        WHERE id_product = ?
        """;

    String sqlLog = """
        INSERT INTO product_stock_logs (product_id, quantity, note)
        VALUES (?, ?, ?)
        """;

    try {
      conn = DBConnection.getConnection();
      conn.setAutoCommit(false);

      pstmtUpdate = conn.prepareStatement(sqlUpdate);
      pstmtUpdate.setInt(1, qty);
      pstmtUpdate.setLong(2, idProduct);
      pstmtUpdate.executeUpdate();

      pstmtLog = conn.prepareStatement(sqlLog);
      pstmtLog.setLong(1, idProduct);
      pstmtLog.setInt(2, qty);
      pstmtLog.setString(3, note);
      pstmtLog.executeUpdate();

      conn.commit();

    } catch (Exception e) {
      if (conn != null) {
        conn.rollback();
      }
      throw e;
    } finally {
      if (pstmtUpdate != null) {
        pstmtUpdate.close();
      }
      if (pstmtLog != null) {
        pstmtLog.close();
      }
      if (conn != null) {
        conn.setAutoCommit(true);
        conn.close();
      }
    }
  }
}