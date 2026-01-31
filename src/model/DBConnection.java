package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

  public static Connection getConnection() throws SQLException {
    String url = "jdbc:mysql://localhost:3306/db_shop_inventory";
    return DriverManager.getConnection(url, "root", "");
  }
}
