package controller;

import java.math.BigDecimal;

import enums.MessageType;
import model.DashboardDAO;
import model.ExpenseDAO;
import view.HomeView;

public class HomeController {
  private HomeView view;
  private DashboardDAO dashboardDAO = new DashboardDAO();
  private ExpenseDAO expenseDAO = new ExpenseDAO();

  public HomeController(HomeView view) {
    this.view = view;
    initController();
    loadData();
  }

  private void initController() {
    view.btnRefresh.addActionListener(e -> loadData());
  }

  public void loadData() {
    try {
      BigDecimal revenue = dashboardDAO.getTodayRevenue();
      BigDecimal expenses = expenseDAO.getTodayExpenseTotal();
      int transCount = dashboardDAO.getTodayTransactionCount();

      BigDecimal profit = revenue.subtract(expenses);

      view.setDashboardStats(revenue, expenses, profit, transCount);

      view.setLowStockData(dashboardDAO.getLowStockProducts(10));

    } catch (Exception e) {
      e.printStackTrace();
     view.showMessage("Gagal load dashboard", MessageType.ERROR);
    }
  }
}