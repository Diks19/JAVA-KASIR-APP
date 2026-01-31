package controller;

import java.util.List;

import enums.MessageType;
import model.Transaction;
import model.TransactionDAO;
import model.TransactionDetail;
import view.HistoryView;

public class HistoryController {
  private HistoryView view;
  private TransactionDAO transactionDAO = new TransactionDAO();

  public HistoryController(HistoryView view) {
    this.view = view;
    addAction();

    loadTransactions();
  }

  private void addAction() {
    view.btnRefresh.addActionListener(e -> loadTransactions());

    view.addSelectionListener(e -> {
      if (!e.getValueIsAdjusting()) {
        loadDetails();
      }
    });
  }

  private void loadTransactions() {
    try {
      List<Transaction> transactionList = transactionDAO.findAll();
      view.setTransactionData(transactionList);
    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Gagal memuat data: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void loadDetails() {
    long id = view.getSelectedTransactionId();

    if (id == -1)
      return;

    try {
      List<TransactionDetail> details = transactionDAO.findDetails(id);
      view.setDetailData(details);

    } catch (Exception e) {
      e.printStackTrace();
      System.err.println("Gagal load detail: " + e.getMessage());
    }
  }
}