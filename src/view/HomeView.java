package view;

import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import enums.MessageType;
import model.Product;

public class HomeView extends JPanel {
  private JLabel lblOmset;
  private JLabel lblTransCount;
  private JLabel lblProfit;
  private JLabel lblExpense;

  private JTable tableLowStock;
  private DefaultTableModel modelLowStock;
  private final NumberFormat currencyFormat = NumberFormat
      .getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());

  public JButton btnRefresh;

  public HomeView() {
    setLayout(new BorderLayout(20, 20));
    setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    // PANEL ATAS
    JPanel topPanel = new JPanel(new BorderLayout());
    JLabel titleLabel = new JLabel("Dashboard Warung");
    titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
    btnRefresh = new JButton("Refresh Data 🔄");

    topPanel.add(titleLabel, BorderLayout.WEST);
    topPanel.add(btnRefresh, BorderLayout.EAST);
    add(topPanel, BorderLayout.NORTH);

    // PANEL TENGAH (KARTU)
    JPanel statsPanel = new JPanel(new GridLayout(1, 4, 20, 0));

    JPanel cardRevenue = createCard("Omset Hari Ini", new Color(46, 204, 113));
    lblOmset = createStatLabel();
    cardRevenue.add(lblOmset);

    JPanel cardTransaction = createCard("Jumlah Transaksi", new Color(52, 152, 219));
    lblTransCount = createStatLabel();
    cardTransaction.add(lblTransCount);

    JPanel cardExpense = createCard("Total Pengeluaran", Color.RED);
    lblExpense = createStatLabel();
    cardExpense.add(lblExpense);

    JPanel cardProfit = createCard("Estimasi Laba Bersih", new Color(243, 156, 18));
    lblProfit = createStatLabel();
    cardProfit.add(lblProfit);

    statsPanel.add(cardRevenue);
    statsPanel.add(cardTransaction);
    statsPanel.add(cardExpense);
    statsPanel.add(cardProfit);

    JPanel statsContainer = new JPanel(new BorderLayout());
    statsContainer.add(statsPanel, BorderLayout.NORTH);

    // PANEL BAWAH (TABEL STOK)
    JPanel lowStockPanel = new JPanel(new BorderLayout());
    lowStockPanel.setBorder(BorderFactory.createTitledBorder("⚠️ Peringatan: Stok Menipis (< 10)"));

    modelLowStock = new DefaultTableModel(new String[] { "Kode", "Nama Barang", "Sisa Stok" }, 0) {
      @Override
      public boolean isCellEditable(int row, int col) {
        return false;
      }
    };
    tableLowStock = new JTable(modelLowStock);
    tableLowStock.setRowHeight(30);
    tableLowStock.setEnabled(false); // Read-only

    lowStockPanel.add(new JScrollPane(tableLowStock), BorderLayout.CENTER);
    statsContainer.add(lowStockPanel, BorderLayout.CENTER);

    add(statsContainer, BorderLayout.CENTER);
  }

  private JPanel createCard(String title, Color bg) {
    JPanel p = new JPanel(new GridLayout(2, 1));
    p.setBackground(bg);
    p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    JLabel lblTitle = new JLabel(title);
    lblTitle.setForeground(Color.WHITE);
    lblTitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
    p.add(lblTitle);
    return p;
  }

  private JLabel createStatLabel() {
    JLabel l = new JLabel("Loading...");
    l.setFont(new Font("SansSerif", Font.BOLD, 36));
    l.setForeground(Color.WHITE);
    return l;
  }

  public void setDashboardStats(BigDecimal revenue, BigDecimal expense, BigDecimal profit, int transCount) {
    lblOmset.setText(currencyFormat.format(revenue));
    lblExpense.setText(currencyFormat.format(expense));
    lblProfit.setText(currencyFormat.format(profit));
    lblTransCount.setText(transCount + " Transaksi");
  }

  public void setLowStockData(List<Product> products) {
    modelLowStock.setRowCount(0);
    for (Product p : products) {
      modelLowStock.addRow(new Object[] {
          p.getProductCode(),
          p.getProductName(),
          p.getStock()
      });
    }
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