package view;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AppView extends JFrame {
  private JPanel mainPanel;
  private CardLayout cardLayout;

  public JButton btnNavHome;
  public JButton btnNavProduct;
  public JButton btnNavTransaction;
  public JButton btnNavHistory;
  public JButton btnNavRestock;
  public JButton btnNavExpense;
  public JButton btnNavReport;

  public AppView() {
    setTitle("Warungku POS System");
    setSize(1280, 720);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setLayout(new BorderLayout());

    // Navigation Header
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(new Color(245, 245, 245));
    headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

    JLabel lblBrand = new JLabel("Warungku Apps");
    lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 18));
    lblBrand.setForeground(new Color(50, 50, 50));

    JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
    navPanel.setOpaque(false);

    btnNavHome = createNavigationButton("Home", "/icons/home.png");
    btnNavProduct = createNavigationButton("Produk", "/icons/product.png");
    btnNavTransaction = createNavigationButton("Kasir", "/icons/cashier.png");
    btnNavHistory = createNavigationButton("Riwayat Transaksi", "/icons/history.png");
    btnNavRestock = createNavigationButton("Restock Produk", "/icons/restock.png");
    btnNavExpense = createNavigationButton("Pengeluaran Toko", "/icons/expense.png");
    btnNavReport = createNavigationButton("Laporan", "/icons/report.png");

    navPanel.add(btnNavHome);
    navPanel.add(btnNavProduct);
    navPanel.add(btnNavTransaction);
    navPanel.add(btnNavHistory);
    navPanel.add(btnNavRestock);
    navPanel.add(btnNavExpense);
    navPanel.add(btnNavReport);

    headerPanel.add(lblBrand, BorderLayout.WEST);
    headerPanel.add(navPanel, BorderLayout.EAST);

    add(headerPanel, BorderLayout.NORTH);

    // Body
    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);
    add(mainPanel, BorderLayout.CENTER);
  }

  private JButton createNavigationButton(String text, String iconPath) {
    JButton button = new JButton(text);

    try {
      java.net.URL imageURL = getClass().getResource(iconPath);
      if (imageURL != null) {
        ImageIcon originalIcon = new ImageIcon(imageURL);
        Image scaledImage = originalIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(scaledImage));
      } else {
        System.err.println("Icon tidak ditemukan: " + iconPath);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    button.setFocusPainted(false);
    button.setIconTextGap(8);
    button.putClientProperty("JButton.buttonType", "roundRect");

    return button;
  }

  public void addView(JPanel view, String name) {
    mainPanel.add(view, name);
  }

  public void showView(String name) {
    cardLayout.show(mainPanel, name);
  }
}