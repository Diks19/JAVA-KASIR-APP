package model;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

  public void addExpense(String desc, BigDecimal amount) throws Exception {
    String sql = """
        INSERT INTO shop_expenses (description, amount, expense_date)
        VALUES (?, ?, CURDATE())
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, desc);
      pstmt.setBigDecimal(2, amount);
      pstmt.executeUpdate();

    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
  }

  public List<Object[]> getTodayExpenses() throws Exception {
    List<Object[]> list = new ArrayList<>();

    String sql = """
        SELECT id_expense, description, amount, expense_date
        FROM shop_expenses
        WHERE expense_date = CURDATE()
        ORDER BY id_expense DESC
        """;

    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

      while (rs.next()) {
        Object[] row = {
            rs.getInt("id_expense"),
            rs.getString("description"),
            rs.getBigDecimal("amount"),
            rs.getTimestamp("expense_date")
        };
        list.add(row);
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw e;
    }
    return list;
  }

  public BigDecimal getTodayExpenseTotal() throws Exception {
    String sql = """
        SELECT SUM(amount)
        FROM shop_expenses
        WHERE expense_date = CURDATE()
        """;

    try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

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
}