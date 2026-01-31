package view;

import java.awt.*;
import java.math.BigDecimal;

import javax.swing.*;

import enums.MessageType;
import enums.Unit;
import model.Product;
import model.ProductCategory;
import model.ProductTableModel;

public class ProductView extends JPanel {
  private long currentIdProduct;

  public JTextField txtSearch;
  public JButton btnSearch;

  public JTextField txtProductCode;
  public JTextField txtProductName;
  public JTextField txtPurchasePrice;
  public JTextField txtSellingPrice;
  public JTextField txtStock;

  public JComboBox<ProductCategory> cmbProductCategory;
  public JComboBox<Unit> cmbUnit;

  public JButton btnSave;
  public JButton btnUpdate;
  public JButton btnDel;
  public JButton btnReset;

  public JTable tableProduct;
  public ProductTableModel tableModel = new ProductTableModel();

  public ProductView() {
    setLayout(new BorderLayout(10, 10));

    // PANEL ATAS (Pencarian)
    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
    searchPanel.setBorder(BorderFactory.createTitledBorder("Filter & Pencarian"));

    JLabel lblSearch = new JLabel("Cari Produk (Nama/Kode):");
    txtSearch = new JTextField(25);
    txtSearch.setFont(new Font("Dialog", Font.PLAIN, 14));

    btnSearch = new JButton("Cari 🔎");
    btnSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));

    searchPanel.add(lblSearch);
    searchPanel.add(txtSearch);
    searchPanel.add(btnSearch);

    add(searchPanel, BorderLayout.NORTH);

    // PANEL KIRI (Form Input + Tombol)
    JPanel formPanel = new JPanel(new BorderLayout());
    formPanel.setBorder(BorderFactory.createTitledBorder("Form Data Produk"));
    formPanel.setMinimumSize(new Dimension(320, 0));

    JPanel inputContainer = new JPanel();
    inputContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    GroupLayout layout = new GroupLayout(inputContainer);
    inputContainer.setLayout(layout);
    layout.setAutoCreateGaps(true);
    layout.setAutoCreateContainerGaps(true);

    JLabel lblCode = new JLabel("Kode Produk");
    JLabel lblCategory = new JLabel("Kategori");
    JLabel lblName = new JLabel("Nama Produk");
    JLabel lblPurchasePrice = new JLabel("Harga Beli");
    JLabel lblSellingPrice = new JLabel("Harga Jual");
    JLabel lblStockLabel = new JLabel("Stok");
    JLabel lblUnit = new JLabel("Satuan");

    txtProductCode = new JTextField();
    cmbProductCategory = new JComboBox<>();
    txtProductName = new JTextField();
    txtPurchasePrice = new JTextField();
    txtSellingPrice = new JTextField();
    txtStock = new JTextField();
    cmbUnit = new JComboBox<>(Unit.values());

    layout.setHorizontalGroup(layout.createSequentialGroup()
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(lblCode)
            .addComponent(lblCategory)
            .addComponent(lblName)
            .addComponent(lblPurchasePrice)
            .addComponent(lblSellingPrice)
            .addComponent(lblStockLabel)
            .addComponent(lblUnit))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(txtProductCode)
            .addComponent(cmbProductCategory)
            .addComponent(txtProductName)
            .addComponent(txtPurchasePrice)
            .addComponent(txtSellingPrice)
            .addComponent(txtStock)
            .addComponent(cmbUnit)));

    layout.setVerticalGroup(layout.createSequentialGroup()
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblCode)
            .addComponent(txtProductCode))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblCategory)
            .addComponent(cmbProductCategory))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblName)
            .addComponent(txtProductName))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblPurchasePrice)
            .addComponent(txtPurchasePrice))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblSellingPrice)
            .addComponent(txtSellingPrice))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblStockLabel)
            .addComponent(txtStock))
        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
            .addComponent(lblUnit)
            .addComponent(cmbUnit)));

    JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    btnSave = new JButton("Simpan");
    btnUpdate = new JButton("Ubah");
    btnDel = new JButton("Hapus");
    btnReset = new JButton("Reset");

    btnSave.setBackground(new Color(0, 153, 51));
    btnSave.setForeground(Color.WHITE);
    btnUpdate.setBackground(new Color(255, 153, 0));
    btnUpdate.setForeground(Color.WHITE);
    btnDel.setBackground(new Color(204, 0, 0));
    btnDel.setForeground(Color.WHITE);

    buttonPanel.add(btnSave);
    buttonPanel.add(btnUpdate);
    buttonPanel.add(btnDel);
    buttonPanel.add(btnReset);

    formPanel.add(inputContainer, BorderLayout.NORTH);
    formPanel.add(buttonPanel, BorderLayout.SOUTH);

    // PANEL KANAN (Tabel Data)
    JPanel tablePanel = new JPanel(new BorderLayout());
    tablePanel.setBorder(BorderFactory.createTitledBorder("Database Produk"));

    tableProduct = new JTable(tableModel);
    tableProduct.setRowHeight(25);
    tableProduct.setFont(new Font("SansSerif", Font.PLAIN, 14));
    tableProduct.setFillsViewportHeight(true);
    tableProduct.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

    JScrollPane scrollPane = new JScrollPane(tableProduct);
    tablePanel.add(scrollPane, BorderLayout.CENTER);

    javax.swing.table.TableRowSorter<ProductTableModel> sorter = new javax.swing.table.TableRowSorter<>(tableModel);
    tableProduct.setRowSorter(sorter);

    // SPLIT PANE
    JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, tablePanel);
    splitPane.setResizeWeight(0.3);
    splitPane.setOneTouchExpandable(true);

    add(splitPane, BorderLayout.CENTER);
  }

  public void resetForm() {
    txtProductCode.setText("");
    txtProductName.setText("");
    txtPurchasePrice.setText("");
    txtSellingPrice.setText("");
    txtStock.setText("");

    if (cmbProductCategory.getItemCount() > 0) {
      cmbProductCategory.setSelectedIndex(0);
    }
    if (cmbUnit.getItemCount() > 0) {
      cmbUnit.setSelectedIndex(0);
    }

    btnSave.setEnabled(true);
    btnUpdate.setEnabled(false);
    btnDel.setEnabled(false);
    tableProduct.clearSelection();
    currentIdProduct = 0;
  }

  public Product getFormData() {
    if (txtProductCode.getText().isBlank()
        || txtProductName.getText().isBlank()
        || txtPurchasePrice.getText().isBlank()
        || txtSellingPrice.getText().isBlank()
        || txtStock.getText().isBlank()) {
      throw new RuntimeException("Mohon Lengkapi Semua Data!");
    }

    Product product = new Product();
    product.setIdProduct(currentIdProduct);
    product.setProductCode(txtProductCode.getText());
    product.setProductCategory((ProductCategory) cmbProductCategory.getSelectedItem());
    product.setProductName(txtProductName.getText());

    try {
      product.setPurchasePrice(new BigDecimal(txtPurchasePrice.getText()));
      product.setSellingPrice(new BigDecimal(txtSellingPrice.getText()));
      product.setStock(Long.parseLong(txtStock.getText()));
    } catch (NumberFormatException e) {
      throw new RuntimeException("Format Angka Salah!");
    }

    product.setUnit((Unit) cmbUnit.getSelectedItem());
    return product;
  }

  public void setFormData(Product product) {
    currentIdProduct = product.getIdProduct();
    txtProductCode.setText(product.getProductCode());
    cmbProductCategory.setSelectedItem(product.getProductCategory());
    txtProductName.setText(product.getProductName());
    txtPurchasePrice.setText(product.getPurchasePrice().toString());
    txtSellingPrice.setText(product.getSellingPrice().toString());
    txtStock.setText(String.valueOf(product.getStock()));
    cmbUnit.setSelectedItem(product.getUnit());
  }

  public String getSearchQuery() {
    return txtSearch.getText();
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
    int result = JOptionPane.showConfirmDialog(this, message, "Konfirmasi", JOptionPane.YES_NO_OPTION);
    return result == JOptionPane.YES_OPTION;
  }
}