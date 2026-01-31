package controller;

import java.math.BigDecimal;
import java.util.List;

import enums.MessageType;
import enums.PaymentType;
import model.Customer;
import model.CustomerDAO;
import model.Product;
import model.ProductDAO;
import model.TransactionDAO;
import view.TransactionView;

public class TransactionController {
  private TransactionView view;
  private ProductDAO productDAO = new ProductDAO();
  private TransactionDAO transactionDAO = new TransactionDAO();
  private CustomerDAO customerDAO = new CustomerDAO();

  public TransactionController(TransactionView view) {
    this.view = view;
    addAction();

    loadCustomers();
    reset();
  }

  private void addTable() {
    String code = view.getBarcode();
    if (code.isBlank())
      return;

    try {
      Product p = productDAO.getProduct(code);

      if (p == null) {
        view.showMessage("Produk Tidak Ditemukan!", MessageType.ERROR);
        view.focusBarcode();
        return;
      }

      if (p.getStock() <= 0) {
        view.showMessage("Stok Habis!", MessageType.ERROR);
        return;
      }

      int qtyInput = view.getQty();

      if (qtyInput <= 0) {
        view.showMessage("Qty harus lebih dari 0!", MessageType.WARNING);
        return;
      }

      boolean isAlreadyInTable = false;
      int rowCount = view.tableModel.getRowCount();

      for (int i = 0; i < rowCount; i++) {
        String codeInTable = (String) view.tableModel.getValueAt(i, 1);

        if (codeInTable.equals(p.getProductCode())) {
          int currentQtyInCart = (int) view.tableModel.getValueAt(i, 4);
          int newTotalQty = currentQtyInCart + qtyInput;

          if (newTotalQty > p.getStock()) {
            view.showMessage("Stok tidak cukup!\nSisa Stok: " + p.getStock() +
                "\nSudah di keranjang: " + currentQtyInCart, MessageType.WARNING);
            return;
          }

          BigDecimal price = (BigDecimal) view.tableModel.getValueAt(i, 3);
          BigDecimal newSubtotal = price.multiply(new BigDecimal(newTotalQty));

          view.updateCartRow(i, newTotalQty, newSubtotal);
          isAlreadyInTable = true;
          break;
        }
      }

      if (!isAlreadyInTable) {
        if (qtyInput > p.getStock()) {
          view.showMessage("Stok tidak cukup! Sisa Stok: " + p.getStock(), MessageType.WARNING);
          return;
        }

        BigDecimal subtotal = p.getSellingPrice().multiply(new BigDecimal(qtyInput));

        Object[] rowData = {
            p.getIdProduct(),
            p.getProductCode(),
            p.getProductName(),
            p.getSellingPrice(),
            qtyInput,
            subtotal
        };

        view.addCartRow(rowData);
      }

      updateGrandTotal();

      updateGrandTotal();
      view.clearBarcode();
      view.setCheckoutEnabled(true);

    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Error: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void deleteTable() {
    int selectedRow = view.tableCart.getSelectedRow();

    if (selectedRow == -1) {
      view.showMessage("Pilih dulu item yang mau dihapus!", MessageType.ERROR);
      return;
    }

    if (view.showConfirm("Yakin Ingin Menghapus Item?")) {
      view.removeCartRow(selectedRow);
      updateGrandTotal();

      if (view.tableCart.getRowCount() == 0) {
        reset();
      } else {
        view.focusBarcode();
      }
    }
  }

  private void createTransaction() {
    if (view.tableModel.getRowCount() == 0) {
      view.showMessage("Keranjang Masih Kosong!", MessageType.WARNING);
      return;
    }

    try {
      BigDecimal total = calculateTotalFromModel();
      BigDecimal pay = view.getPaymentAmount();
      PaymentType selectedType = view.getSelectedPaymentType();
      Customer selectedCustomer = view.getSelectedCustomer();

      if (selectedType == PaymentType.CASH && pay.compareTo(total) < 0) {
        view.showMessage("Uang pembayaran kurang! (Pilih KASBON jika ingin hutang)", MessageType.WARNING);
        return;
      }

      BigDecimal change = pay.subtract(total);

      long customerId = (selectedCustomer != null) ? selectedCustomer.getIdCustomer() : 1;

      transactionDAO.saveTransaction(total, pay, change, view.tableModel, selectedType.name(), customerId);

      String msg = (selectedType == PaymentType.DEBT)
          ? "Transaksi KASBON Berhasil!"
          : "Transaksi Lunas!";

      view.showMessage(msg, MessageType.INFO);

      reset();

    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Gagal: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void updateGrandTotal() {
    BigDecimal total = calculateTotalFromModel();

    view.setGrandTotal(total);

    calculateChange();
  }

  private BigDecimal calculateTotalFromModel() {
    BigDecimal total = BigDecimal.ZERO;
    for (int i = 0; i < view.tableModel.getRowCount(); i++) {
      BigDecimal sub = (BigDecimal) view.tableModel.getValueAt(i, 5);
      total = total.add(sub);
    }
    return total;
  }

  private void calculateChange() {
    BigDecimal total = calculateTotalFromModel();
    BigDecimal pay = view.getPaymentAmount();

    if (total.compareTo(BigDecimal.ZERO) == 0)
      return;

    BigDecimal change = pay.subtract(total);
    PaymentType type = view.getSelectedPaymentType();

    boolean isDebt = change.compareTo(BigDecimal.ZERO) < 0;
    String prefix = "";

    if (isDebt) {
      prefix = (type == PaymentType.DEBT) ? "Hutang" : "-";
    } else {
      prefix = "+";
    }

    view.setChangeDisplay(change, isDebt, prefix);
  }

  private void reset() {
    view.resetTransaction();
  }

  private void loadCustomers() {
    view.cmbCustomer.removeAllItems();
    try {
      List<Customer> customerList = customerDAO.getAllCustomers();
      for (Customer customer : customerList) {
        view.cmbCustomer.addItem(customer);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private void addAction() {
    view.btnAdd.addActionListener(e -> addTable());
    view.btnDeleteRow.addActionListener(e -> deleteTable());
    view.btnCancel.addActionListener(e -> reset());
    view.btnCheckout.addActionListener(e -> createTransaction());

    view.txtPay.addActionListener(e -> calculateChange());
    view.txtPay.addKeyListener(new java.awt.event.KeyAdapter() {
      public void keyReleased(java.awt.event.KeyEvent evt) {
        calculateChange();
      }
    });
    view.cmbPaymentType.addActionListener(e -> calculateChange());

    view.btnAddCustomer.addActionListener(e -> {
      String customerName = view.showInputDialog("Nama Pelanggan Baru:");
      if (customerName != null && !customerName.isEmpty()) {
        String customerPhone = view.showInputDialog("Nomor Telepon Pelanggan Baru:");
        if (customerPhone != null && !customerPhone.isEmpty()) {
          try {
            customerDAO.addCustomer(customerName, customerPhone);
            loadCustomers();
            view.cmbCustomer.setSelectedIndex(view.cmbCustomer.getItemCount() - 1);
            view.showMessage("Berhasil Menambahkan Pelanggan: " + customerName, MessageType.INFO);
          } catch (Exception exception) {
            exception.printStackTrace();
            view.showMessage("Gagal menambahkan pelanggan: " + exception.getMessage(), MessageType.ERROR);
          }
        }
      }
    });
  }
}
