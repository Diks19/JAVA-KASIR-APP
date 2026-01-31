package controller;

import java.math.BigDecimal;
import java.util.List;

import enums.MessageType;
import model.ExpenseDAO;
import view.ExpenseView;

public class ExpenseController {
  private ExpenseView view;
  private ExpenseDAO expenseDAO = new ExpenseDAO();

  public ExpenseController(ExpenseView view) {
    this.view = view;
    addAction();
    loadData();
  }

  private void addAction() {
    view.btnSave.addActionListener(e -> saveExpense());
  }

  private void saveExpense() {
    String description = view.getDescriptionInput();
    BigDecimal amount = view.getAmountInput();

    if (description.isEmpty()) {
      view.showMessage("Keterangan tidak boleh kosong!", MessageType.WARNING);
      return;
    }

    if (amount == null) {
      view.showMessage("Jumlah harus angka valid!", MessageType.WARNING);
      return;
    }

    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
      view.showMessage("Jumlah harus lebih dari 0!", MessageType.WARNING);
      return;
    }

    try {
      expenseDAO.addExpense(description, amount);

      view.showMessage("Pengeluaran Berhasil Disimpan", MessageType.INFO);
      view.clearForm();

      loadData();
    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Error: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void loadData() {
    try {
      List<Object[]> expenseList = expenseDAO.getTodayExpenses();

      view.setExpenseList(expenseList);
    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Gagal load data: " + e.getMessage(), MessageType.ERROR);
    }
  }
}