package view;

import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import enums.MessageType;
import enums.PaymentType;
import model.Customer;

public class TransactionView extends JPanel {
  private JTextField txtBarcode;
  private JTextField txtQty;
  public JTextField txtPay;

  public JComboBox<PaymentType> cmbPaymentType;
  public JComboBox<Customer> cmbCustomer;

  public JTable tableCart;
  public DefaultTableModel tableModel;
  private NumberFormat currencyFormat = NumberFormat
      .getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());

  private JLabel lblGrandTotal;
  private JLabel lblChange;

  public JButton btnAdd;
  public JButton btnCheckout;
  public JButton btnCancel;
  public JButton btnDeleteRow;
  public JButton btnAddCustomer;

  public TransactionView() {
    setLayout(new BorderLayout(10, 10));

    // PANEL ATAS (Input Pelanggan)
    JPanel customerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
    customerPanel.setBorder(BorderFactory.createTitledBorder("Pelanggan"));
    customerPanel.add(new JLabel("Pilih:"));

    cmbCustomer = new JComboBox<>();
    cmbCustomer.setPreferredSize(new Dimension(150, 25));
    customerPanel.add(cmbCustomer);

    btnAddCustomer = new JButton("Baru");
    btnAddCustomer.setFont(new Font("SansSerif", Font.PLAIN, 11));
    customerPanel.add(btnAddCustomer);

    // PANEL ATAS (Input Produk)
    JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10));
    inputPanel.setBorder(BorderFactory.createTitledBorder("Input Transaksi"));

    JLabel lblBarcode = new JLabel("Kode:");
    lblBarcode.setFont(new Font("SansSerif", Font.PLAIN, 11));
    txtBarcode = new JTextField(12);
    txtBarcode.setFont(new Font("Dialog", Font.BOLD, 12));

    JLabel lblQtyLabel = new JLabel("Qty:");
    lblQtyLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
    txtQty = new JTextField("1", 3);
    txtQty.setHorizontalAlignment(JTextField.CENTER);
    txtQty.setFont(new Font("Dialog", Font.BOLD, 12));

    btnAdd = new JButton("Tambah");
    btnAdd.setFont(new Font("SansSerif", Font.PLAIN, 11));

    inputPanel.add(lblBarcode);
    inputPanel.add(txtBarcode);
    inputPanel.add(lblQtyLabel);
    inputPanel.add(txtQty);
    inputPanel.add(btnAdd);

    JPanel headerContainer = new JPanel(new GridLayout(2, 1));
    headerContainer.add(customerPanel);
    headerContainer.add(inputPanel);

    add(headerContainer, BorderLayout.NORTH);

    // PANEL KIRI (Tabel Keranjang)
    JPanel cartPanel = new JPanel(new BorderLayout());
    cartPanel.setBorder(BorderFactory.createTitledBorder("Keranjang Belanja"));

    String[] cartColumns = { "ID", "Kode", "Nama Produk", "Harga", "Qty", "Subtotal" };

    tableModel = new DefaultTableModel(cartColumns, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    tableCart = new JTable(tableModel);
    tableCart.setRowHeight(25);
    tableCart.setFont(new Font("SansSerif", Font.PLAIN, 11));
    tableCart.setFillsViewportHeight(true);
    tableCart.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

    // Sembunyikan kolom ID
    tableCart.getColumnModel().getColumn(0).setMinWidth(0);
    tableCart.getColumnModel().getColumn(0).setMaxWidth(0);
    tableCart.getColumnModel().getColumn(0).setWidth(0);

    // Set lebar kolom
    tableCart.getColumnModel().getColumn(1).setPreferredWidth(70);
    tableCart.getColumnModel().getColumn(2).setPreferredWidth(200);
    tableCart.getColumnModel().getColumn(3).setPreferredWidth(80);
    tableCart.getColumnModel().getColumn(4).setPreferredWidth(50);
    tableCart.getColumnModel().getColumn(5).setPreferredWidth(80);

    JScrollPane scrollPane = new JScrollPane(tableCart);
    cartPanel.add(scrollPane, BorderLayout.CENTER);

    // PANEL KANAN (Total & Pembayaran)
    JPanel paymentPanel = new JPanel();
    paymentPanel.setLayout(new BoxLayout(paymentPanel, BoxLayout.Y_AXIS));
    paymentPanel.setMinimumSize(new Dimension(250, 0));
    paymentPanel.setPreferredSize(new Dimension(350, 0));
    paymentPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 10));

    JPanel totalPanel = new JPanel(new BorderLayout());
    totalPanel.setBorder(BorderFactory.createTitledBorder("Total Belanja"));
    totalPanel.setBackground(Color.WHITE);
    totalPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

    lblGrandTotal = new JLabel("Rp 0");
    lblGrandTotal.setFont(new Font("SansSerif", Font.BOLD, 32));
    lblGrandTotal.setForeground(new Color(0, 153, 51));
    lblGrandTotal.setHorizontalAlignment(SwingConstants.RIGHT);
    lblGrandTotal.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    totalPanel.add(lblGrandTotal, BorderLayout.CENTER);

    JPanel paymentDetailPanel = new JPanel(new GridLayout(0, 1, 5, 5));
    paymentDetailPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createTitledBorder("Pembayaran"),
        BorderFactory.createEmptyBorder(10, 10, 10, 10)));
    paymentDetailPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Short.MAX_VALUE));

    JLabel lblPaymentType = new JLabel("Tipe Pembayaran:");
    lblPaymentType.setFont(new Font("SansSerif", Font.PLAIN, 12));
    cmbPaymentType = new JComboBox<>(PaymentType.values());
    cmbPaymentType.setFont(new Font("Dialog", Font.PLAIN, 12));

    JLabel lblPayAmount = new JLabel("Bayar (Cash):");
    lblPayAmount.setFont(new Font("SansSerif", Font.PLAIN, 12));
    txtPay = new JTextField();
    txtPay.setFont(new Font("Dialog", Font.BOLD, 16));
    txtPay.setMargin(new Insets(4, 4, 4, 4));

    JLabel lblChangeLabel = new JLabel("Kembalian:");
    lblChangeLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
    lblChange = new JLabel("Rp 0");
    lblChange.setFont(new Font("Dialog", Font.BOLD, 16));
    lblChange.setForeground(Color.BLUE);

    paymentDetailPanel.add(lblPaymentType);
    paymentDetailPanel.add(cmbPaymentType);
    paymentDetailPanel.add(lblPayAmount);
    paymentDetailPanel.add(txtPay);
    paymentDetailPanel.add(lblChangeLabel);
    paymentDetailPanel.add(lblChange);

    JPanel actionPanel = new JPanel(new GridLayout(3, 1, 5, 5));
    actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
    actionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

    btnDeleteRow = new JButton("Hapus Item");
    btnCancel = new JButton("Batal");
    btnCheckout = new JButton("PROSES BAYAR");

    btnCheckout.setBackground(new Color(0, 102, 204));
    btnCheckout.setForeground(Color.WHITE);
    btnCheckout.setFont(new Font("SansSerif", Font.BOLD, 11));

    btnDeleteRow.setFont(new Font("SansSerif", Font.PLAIN, 11));
    btnCancel.setFont(new Font("SansSerif", Font.PLAIN, 11));

    actionPanel.add(btnDeleteRow);
    actionPanel.add(btnCancel);
    actionPanel.add(btnCheckout);

    paymentPanel.add(totalPanel);
    paymentPanel.add(Box.createVerticalStrut(5));
    paymentPanel.add(paymentDetailPanel);
    paymentPanel.add(Box.createVerticalGlue());
    paymentPanel.add(actionPanel);

    JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, cartPanel, paymentPanel);
    splitPane.setResizeWeight(0.7);
    splitPane.setOneTouchExpandable(true);

    add(splitPane, BorderLayout.CENTER);
  }

  public String getBarcode() {
    return txtBarcode.getText().trim();
  }

  public int getQty() {
    try {
      return Integer.parseInt(txtQty.getText().trim());
    } catch (NumberFormatException e) {
      return 1;
    }
  }

  public BigDecimal getPaymentAmount() {
    String text = txtPay.getText().trim();
    if (text.isEmpty())
      return BigDecimal.ZERO;
    try {
      return new BigDecimal(text);
    } catch (NumberFormatException e) {
      return BigDecimal.ZERO;
    }
  }

  public PaymentType getSelectedPaymentType() {
    return (PaymentType) cmbPaymentType.getSelectedItem();
  }

  public Customer getSelectedCustomer() {
    return (Customer) cmbCustomer.getSelectedItem();
  }

  public void setGrandTotal(BigDecimal total) {
    lblGrandTotal.setText(currencyFormat.format(total));
  }

  public void setChangeDisplay(BigDecimal change, boolean isDebt, String prefixText) {
    lblChange.setText(prefixText + " " + currencyFormat.format(change.abs()));

    if (isDebt) {
      lblChange.setForeground(Color.RED);
    } else {
      lblChange.setForeground(Color.BLUE); 
    }
  }

  public void addCartRow(Object[] rowData) {
    tableModel.addRow(rowData);
  }

  public void updateCartRow(int row, int qty, BigDecimal subtotal) {
    tableModel.setValueAt(qty, row, 4);
    tableModel.setValueAt(subtotal, row, 5);
  }

  public void removeCartRow(int row) {
    tableModel.removeRow(row);
  }

  public void resetTransaction() {
    txtBarcode.setText("");
    txtQty.setText("1");
    tableModel.setRowCount(0);
    lblGrandTotal.setText(currencyFormat.format(BigDecimal.ZERO));
    txtPay.setText("");
    lblChange.setText(currencyFormat.format(BigDecimal.ZERO));
    lblChange.setForeground(Color.BLUE);
    txtBarcode.requestFocus();

    setCheckoutEnabled(false);
  }

  public void setCheckoutEnabled(boolean enabled) {
    btnCheckout.setEnabled(enabled);
    btnCancel.setEnabled(enabled);
    btnDeleteRow.setEnabled(enabled);
  }

  public void focusBarcode() {
    txtBarcode.requestFocus();
    txtBarcode.selectAll();
  }

  public void clearBarcode() {
    txtBarcode.setText("");
    txtQty.setText("1");
    txtBarcode.requestFocus();
  }

  public void showMessage(String message, MessageType type) {
    int messageType = switch (type) {
      case INFO -> JOptionPane.INFORMATION_MESSAGE;
      case ERROR -> JOptionPane.ERROR_MESSAGE;
      case WARNING -> JOptionPane.WARNING_MESSAGE;
    };
    JOptionPane.showMessageDialog(this, message, "Info", messageType);
  }

  public boolean showConfirm(String message) {
    return JOptionPane.showConfirmDialog(this, message, "Konfirmasi",
        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
  }

  public String showInputDialog(String message) {
    return JOptionPane.showInputDialog(this, message);
  }
}