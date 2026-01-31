package model;

import java.sql.*;
import java.util.List;
import java.math.BigDecimal;
import javax.swing.table.DefaultTableModel;

public class TransactionDAO {
  public void saveTransaction(BigDecimal total, BigDecimal pay, BigDecimal change, DefaultTableModel cartModel,
      String paymentType, long customerId) throws Exception {
    Connection conn = null;
    PreparedStatement pstmtTransaction = null;
    PreparedStatement pstmtDetailTransaction = null;
    PreparedStatement pstmtUpdateStock = null;
    ResultSet rs = null;

    String sqlTransaction = "INSERT INTO transactions (transaction_date, total_amount, paid_amount, change_amount, payment_type, customer_id) VALUES (NOW(), ?, ?, ?, ?, ?)";

    String sqlDetailTransaction = "INSERT INTO transaction_details (transaction_id, product_id, price, quantity, subtotal) VALUES (?, ?, ?, ?, ?)";

    String sqlStock = "UPDATE products SET stock = stock - ? WHERE id_product = ?";

    try {
      conn = DBConnection.getConnection();

      conn.setAutoCommit(false);

      pstmtTransaction = conn.prepareStatement(sqlTransaction, Statement.RETURN_GENERATED_KEYS);
      pstmtTransaction.setBigDecimal(1, total);
      pstmtTransaction.setBigDecimal(2, pay);
      pstmtTransaction.setBigDecimal(3, change);
      pstmtTransaction.setString(4, paymentType);
      pstmtTransaction.setLong(5, customerId);

      pstmtTransaction.executeUpdate();

      rs = pstmtTransaction.getGeneratedKeys();
      long idTransaction = 0;
      if (rs.next()) {
        idTransaction = rs.getLong(1);
      } else {
        throw new Exception("Gagal mendapatkan ID Transaksi!");
      }

      pstmtDetailTransaction = conn.prepareStatement(sqlDetailTransaction);
      pstmtUpdateStock = conn.prepareStatement(sqlStock);

      for (int i = 0; i < cartModel.getRowCount(); i++) {

        Long idProduct = (Long) cartModel.getValueAt(i, 0);
        BigDecimal price = (BigDecimal) cartModel.getValueAt(i, 3);
        int qty = (Integer) cartModel.getValueAt(i, 4);
        BigDecimal subtotal = (BigDecimal) cartModel.getValueAt(i, 5);

        pstmtDetailTransaction.setLong(1, idTransaction);
        pstmtDetailTransaction.setLong(2, idProduct);
        pstmtDetailTransaction.setBigDecimal(3, price);
        pstmtDetailTransaction.setInt(4, qty);
        pstmtDetailTransaction.setBigDecimal(5, subtotal);
        pstmtDetailTransaction.addBatch();

        pstmtUpdateStock.setInt(1, qty);
        pstmtUpdateStock.setLong(2, idProduct);
        pstmtUpdateStock.addBatch();
      }

      pstmtDetailTransaction.executeBatch();
      pstmtUpdateStock.executeBatch();

      conn.commit();

    } catch (Exception e) {
      if (conn != null)
        conn.rollback();
      throw e;
    } finally {
      if (rs != null)
        rs.close();
      if (pstmtTransaction != null)
        pstmtTransaction.close();
      if (pstmtDetailTransaction != null)
        pstmtDetailTransaction.close();
      if (pstmtUpdateStock != null)
        pstmtUpdateStock.close();
      if (conn != null) {
        conn.setAutoCommit(true);
        conn.close();
      }
    }
  }

  public List<Transaction> findAll() throws Exception {
    List<Transaction> list = new java.util.ArrayList<>();
    String sql = """
        SELECT t.*, c.name AS customer_name
        FROM transactions t
        JOIN customers c ON t.customer_id = c.id_customer
        ORDER BY t.transaction_date DESC
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

      while (rs.next()) {
        Transaction t = new Transaction();
        t.setIdTransaction(rs.getLong("id_transaction"));
        t.setTransactionDate(rs.getTimestamp("transaction_date").toLocalDateTime());
        t.setTotalAmount(rs.getBigDecimal("total_amount"));
        t.setPaidAmount(rs.getBigDecimal("paid_amount"));
        t.setChangeAmount(rs.getBigDecimal("change_amount"));

        String typeStr = rs.getString("payment_type");
        if (typeStr != null) {
          t.setPaymentType(enums.PaymentType.valueOf(typeStr));
        }

        t.setCustomerName(rs.getString("customer_name"));

        list.add(t);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return list;
  }

  public List<TransactionDetail> findDetails(long transactionId) throws Exception {
    List<TransactionDetail> list = new java.util.ArrayList<>();
    String sql = "SELECT d.*, p.product_name, p.product_code " +
        "FROM transaction_details d " +
        "JOIN products p ON d.product_id = p.id_product " +
        "WHERE d.transaction_id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setLong(1, transactionId);
      ResultSet rs = pstmt.executeQuery();

      while (rs.next()) {
        TransactionDetail d = new TransactionDetail();
        d.setIdDetailTransaction(rs.getLong("id_detail_transaction"));
        d.setPrice(rs.getBigDecimal("price"));
        d.setQuantity(rs.getInt("quantity"));
        d.setSubTotal(rs.getBigDecimal("subtotal"));

        Product p = new Product();
        p.setProductCode(rs.getString("product_code"));
        p.setProductName(rs.getString("product_name"));
        d.setProduct(p);

        list.add(d);
      }
    }
    return list;
  }

}