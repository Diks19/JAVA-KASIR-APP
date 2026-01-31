package controller;

import javax.swing.*;

import view.AppView;
import view.ExpenseView;
import view.HistoryView;
import view.HomeView;
import view.ProductView;
import view.ReportView;
import view.RestockView;
import view.TransactionView;

public class AppController {
  private AppView view;

  public AppController(AppView view) {
    this.view = view;
    view.setExtendedState(JFrame.MAXIMIZED_BOTH);

    addAction();
  }

  private void addAction() {
    HomeView homeView = new HomeView();
    new HomeController(homeView);

    ProductView productView = new ProductView();
    new ProductController(productView);

    TransactionView transactionView = new TransactionView();
    new TransactionController(transactionView);

    HistoryView historyView = new HistoryView();
    new HistoryController(historyView);

    RestockView restockView = new RestockView();
    new RestockController(restockView);

    ExpenseView expenseView = new ExpenseView();
    new ExpenseController(expenseView);

    ReportView reportView = new ReportView();
    new ReportController(reportView);

    view.addView(homeView, "HOME");
    view.addView(productView, "PRODUCT");
    view.addView(transactionView, "TRANSACTION");
    view.addView(historyView, "HISTORY");
    view.addView(restockView, "RESTOCK");
    view.addView(expenseView, "EXPENSE");
    view.addView(reportView, "REPORT");

    view.btnNavHome.addActionListener(e -> view.showView("HOME"));
    view.btnNavProduct.addActionListener(e -> view.showView("PRODUCT"));
    view.btnNavTransaction.addActionListener(e -> view.showView("TRANSACTION"));
    view.btnNavHistory.addActionListener(e -> view.showView("HISTORY"));
    view.btnNavRestock.addActionListener(e -> view.showView("RESTOCK"));
    view.btnNavExpense.addActionListener(e -> view.showView("EXPENSE"));
    view.btnNavReport.addActionListener(e -> view.showView("REPORT"));

    view.showView("HOME");
  }
}