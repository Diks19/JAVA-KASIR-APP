package view;

import java.awt.*;

import javax.swing.*;

import enums.MessageType;

public class RestockView extends JPanel {
  private JTextField txtSearch;
  public JButton btnSearch;

  public JLabel lblCode;
  private JLabel lblName;
  private JLabel lblCurrentStock;

  private JTextField txtQtyAdd;
  private JTextField txtNote;
  public JButton btnSave;

  private long selectedProductId = 0;

  public RestockView() {
    setLayout(new BorderLayout(20, 20));
    setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    // PANEL PENCARIAN
    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    txtSearch = new JTextField(20);
    btnSearch = new JButton("Cari Kode/Nama 🔍");

    searchPanel.add(new JLabel("Cari Produk:"));
    searchPanel.add(txtSearch);
    searchPanel.add(btnSearch);

    add(searchPanel, BorderLayout.NORTH);

    // PANEL FORM INPUT
    JPanel formPanel = new JPanel(new GridBagLayout());
    formPanel.setBorder(BorderFactory.createTitledBorder("Input Stok Masuk"));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.anchor = GridBagConstraints.WEST;

    gbc.gridx = 0;
    gbc.gridy = 0;
    formPanel.add(new JLabel("Nama Barang:"), gbc);
    gbc.gridx = 1;
    lblName = new JLabel("-");
    lblName.setFont(new Font("SansSerif", Font.BOLD, 14));
    formPanel.add(lblName, gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    formPanel.add(new JLabel("Stok Sekarang:"), gbc);
    gbc.gridx = 1;
    lblCurrentStock = new JLabel("0");
    formPanel.add(lblCurrentStock, gbc);

    gbc.gridx = 0;
    gbc.gridy = 2;
    formPanel.add(new JLabel("Tambah Stok (+):"), gbc);
    gbc.gridx = 1;
    txtQtyAdd = new JTextField(10);
    formPanel.add(txtQtyAdd, gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    formPanel.add(new JLabel("Catatan / Supplier:"), gbc);
    gbc.gridx = 1;
    txtNote = new JTextField(20);
    formPanel.add(txtNote, gbc);

    gbc.gridx = 1;
    gbc.gridy = 4;
    btnSave = new JButton("SIMPAN STOK ✅");
    btnSave.setBackground(new Color(46, 204, 113));
    btnSave.setForeground(Color.WHITE);
    btnSave.setEnabled(false);
    formPanel.add(btnSave, gbc);

    add(formPanel, BorderLayout.CENTER);
  }

  public String getSearchKeyword() {
    return txtSearch.getText().trim();
  }
  
  public int getInputQty() {
    try {
      return Integer.parseInt(txtQtyAdd.getText().trim());
    } catch (NumberFormatException e) {
      return 0;
    }
  }

  public String getInputNote() {
    return txtNote.getText().trim();
  }

  public void setProductInfo(long id, String name, long stock) {
    this.selectedProductId = id;
    this.lblName.setText(name);
    this.lblCurrentStock.setText(String.valueOf(stock));
    this.btnSave.setEnabled(true);
    this.txtQtyAdd.requestFocus();
  }

  public long getSelectedProductId() {
    return selectedProductId;
  }

  public void resetForm() {
    selectedProductId = 0;
    lblName.setText("-");
    lblCurrentStock.setText("0");
    txtQtyAdd.setText("");
    txtNote.setText("");
    txtSearch.setText("");
    btnSave.setEnabled(false);
    txtSearch.requestFocus();
  }

  public void addSearchListener(java.awt.event.ActionListener l) {
    btnSearch.addActionListener(l);
    txtSearch.addActionListener(l);
  }

  public void showMessage(String message, MessageType type) {
    int messageType = switch (type) {
      case INFO -> JOptionPane.INFORMATION_MESSAGE;
      case ERROR -> JOptionPane.ERROR_MESSAGE;
      case WARNING -> JOptionPane.WARNING_MESSAGE;
    };
    JOptionPane.showMessageDialog(this, message, "Info", messageType);
  }
}