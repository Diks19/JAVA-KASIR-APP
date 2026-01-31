package model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ReportDAO {
  private NumberFormat currencyFormat = NumberFormat
      .getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());

  public List<String[]> getTopSellingProducts() throws Exception {
    String query = """
            SELECT
                p.product_code,
                p.product_name,
                SUM(d.quantity) as total_terjual,
                p.stock as sisa_stok,
                SUM(d.subtotal) as total_omset
            FROM transaction_details d
            JOIN products p ON d.product_id = p.id_product
            GROUP BY p.id_product, p.product_name
            ORDER BY total_terjual DESC
            LIMIT 20
        """;

    List<String[]> result = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      while (rs.next()) {
        result.add(new String[] {
            rs.getString("product_code"),
            rs.getString("product_name"),
            rs.getString("total_terjual") + " pcs",
            rs.getString("sisa_stok"),
            currencyFormat.format(rs.getBigDecimal("total_omset"))
        });
      }
    }
    return result;
  }

  public List<String[]> getDailySalesReport() throws Exception {
    String query = """
        SELECT
          DATE(t.transaction_date) as tanggal,
          COUNT(*) as jumlah_transaksi,
          SUM(t.total_amount) as total_penjualan,
          SUM(t.paid_amount) as tunai,
          SUM(CASE WHEN t.payment_type = 'DEBT' THEN t.total_amount ELSE 0 END) as kasbon
        FROM transactions t
        WHERE DATE(t.transaction_date) = CURDATE()
        GROUP BY DATE(t.transaction_date)
        """;

    List<String[]> result = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      while (rs.next()) {
        result.add(new String[] {
            rs.getString("tanggal"),
            rs.getString("jumlah_transaksi"),
            currencyFormat.format(rs.getBigDecimal("total_penjualan")),
            currencyFormat.format(rs.getBigDecimal("tunai")),
            currencyFormat.format(rs.getBigDecimal("kasbon"))
        });
      }
    }
    return result;
  }

  public List<String[]> getMonthlySalesReport() throws Exception {
    String query = """
        SELECT
          DATE_FORMAT(t.transaction_date, '%Y-%m') as bulan,
          COUNT(*) as jumlah_transaksi,
          SUM(t.total_amount) as total_penjualan,
          SUM(t.paid_amount) as tunai,
          SUM(CASE WHEN t.payment_type = 'DEBT' THEN t.total_amount ELSE 0 END) as kasbon
        FROM transactions t
        GROUP BY DATE_FORMAT(t.transaction_date, '%Y-%m')
        ORDER BY bulan DESC
        LIMIT 12
        """;

    List<String[]> result = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      while (rs.next()) {
        result.add(new String[] {
            rs.getString("bulan"),
            rs.getString("jumlah_transaksi"),
            currencyFormat.format(rs.getBigDecimal("total_penjualan")),
            currencyFormat.format(rs.getBigDecimal("tunai")),
            currencyFormat.format(rs.getBigDecimal("kasbon"))
        });
      }
    }
    return result;
  }

  public List<String[]> getExpenseReport() throws Exception {
    String query = """
        SELECT
          DATE(expense_date) as tanggal,
          description as keterangan,
          amount as jumlah
        FROM shop_expenses
        WHERE DATE(expense_date) = CURDATE()
        ORDER BY expense_date DESC
        """;

    List<String[]> result = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      while (rs.next()) {
        result.add(new String[] {
            rs.getString("tanggal"),
            rs.getString("keterangan"),
            currencyFormat.format(rs.getBigDecimal("jumlah"))
        });
      }
    }
    return result;
  }

  public List<String[]> getLowStockReport() throws Exception {
    String query = """
        SELECT product_code, product_name, stock, unit
            FROM products
            WHERE stock < 10
            ORDER BY stock ASC
        """;

    List<String[]> result = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      while (rs.next()) {
        result.add(new String[] {
            rs.getString("product_code"),
            rs.getString("product_name"),
            rs.getString("stock"),
            rs.getString("unit"),
            "URGENT RESTOCK"
        });
      }
    }
    return result;
  }

  public List<String[]> getDebtReport() throws Exception {
    String query = """
        SELECT
          c.id_customer,
          c.name as nama_pelanggan,
          COUNT(t.id_transaction) as jumlah_transaksi,
          SUM(CASE WHEN t.payment_type = 'DEBT' THEN t.total_amount ELSE 0 END) as total_hutang
        FROM customers c
        LEFT JOIN transactions t ON c.id_customer = t.customer_id
        GROUP BY c.id_customer, c.name
        HAVING total_hutang > 0
        ORDER BY total_hutang DESC
        """;

    List<String[]> result = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      while (rs.next()) {
        result.add(new String[] {
            rs.getString("id_customer"),
            rs.getString("nama_pelanggan"),
            rs.getString("jumlah_transaksi"),
            currencyFormat.format(rs.getBigDecimal("total_hutang"))
        });
      }
    }
    return result;
  }

  public BigDecimal getTotalExpense() throws Exception {
    String query = """
        SELECT COALESCE(SUM(amount), 0) as total
        FROM expenses
        WHERE DATE(expense_date) = CURDATE()
        """;

    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {

      if (rs.next()) {
        return rs.getBigDecimal("total");
      }
    }
    return BigDecimal.ZERO;
  }
}
