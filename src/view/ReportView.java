package view;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import enums.MessageType;

public class ReportView extends JPanel {
  private JComboBox<String> cmbReportType;
  private JComboBox<String> cmbExportFormat;

  private JButton btnGenerate;
  private JButton btnReset;

  private JTable tablePreview;
  private DefaultTableModel tableModel;

  private JLabel lblStatus;

  public ReportView() {
    setLayout(new BorderLayout(10, 10));
    setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    // PANEL KONTROL (ATAS)
    JPanel controlPanel = new JPanel(new GridBagLayout());
    controlPanel.setBorder(BorderFactory.createTitledBorder("Pengaturan Laporan"));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 10, 5, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1.0;

    gbc.gridx = 0;
    gbc.gridy = 0;
    controlPanel.add(new JLabel("Jenis Laporan:"), gbc);

    gbc.gridx = 1;
    gbc.gridy = 0;
    String[] reportTypes = {
        "-- Pilih Laporan --",
        "Laporan Penjualan Harian",
        "Laporan Penjualan Bulanan",
        "Laporan Produk Terlaris", 
        "Laporan Stok Menipis", 
        "Laporan Pengeluaran",
        "Laporan Piutang (Kasbon)"
    };
    cmbReportType = new JComboBox<>(reportTypes);
    controlPanel.add(cmbReportType, gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    controlPanel.add(new JLabel("Format Export:"), gbc);

    gbc.gridx = 1;
    gbc.gridy = 1;
    String[] exportFormats = { "Excel (.xlsx)", "CSV (.csv)", "PDF (.pdf)" };
    cmbExportFormat = new JComboBox<>(exportFormats);
    controlPanel.add(cmbExportFormat, gbc);

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    btnGenerate = new JButton("Tampilkan & Export 📊");
    btnGenerate.setBackground(new Color(52, 152, 219));
    btnGenerate.setForeground(Color.WHITE);
    btnGenerate.setPreferredSize(new Dimension(200, 35));

    btnReset = new JButton("Reset");
    btnReset.setPreferredSize(new Dimension(100, 35));

    buttonPanel.add(btnGenerate);
    buttonPanel.add(btnReset);

    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 2;
    controlPanel.add(buttonPanel, gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;
    lblStatus = new JLabel("Siap membuat laporan...");
    lblStatus.setFont(new Font("SansSerif", Font.ITALIC, 11));
    lblStatus.setForeground(Color.GRAY);
    controlPanel.add(lblStatus, gbc);

    add(controlPanel, BorderLayout.NORTH);

    // PANEL PREVIEW LAPORAN
    JPanel reportPanel = new JPanel(new BorderLayout());
    reportPanel.setBorder(BorderFactory.createTitledBorder("Preview Data"));

    tableModel = new DefaultTableModel();
    tablePreview = new JTable(tableModel);
    tablePreview.setRowHeight(25);
    tablePreview.setFont(new Font("SansSerif", Font.PLAIN, 12));
    tablePreview.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
    tablePreview.getTableHeader().setBackground(new Color(240, 240, 240));
    tablePreview.setFillsViewportHeight(true);
    tablePreview.setEnabled(false);

    JScrollPane scrollPane = new JScrollPane(tablePreview);
    reportPanel.add(scrollPane, BorderLayout.CENTER);

    add(reportPanel, BorderLayout.CENTER);
  }

  public String getSelectedReportType() {
    return (String) cmbReportType.getSelectedItem();
  }

  public String getSelectedExportFormat() {
    return (String) cmbExportFormat.getSelectedItem();
  }

  public void addGenerateListener(ActionListener l) {
    btnGenerate.addActionListener(l);
  }

  public void addResetListener(ActionListener l) {
    btnReset.addActionListener(l);
  }

  public void setStatus(String message) {
    lblStatus.setText(message);
  }

  public void setPreviewData(String[] headers, List<String[]> data) {
    tableModel.setRowCount(0);
    tableModel.setColumnIdentifiers(headers);

    for (String[] row : data) {
      tableModel.addRow(row);
    }
  }

  public void clearPreview() {
    tableModel.setRowCount(0);
    tableModel.setColumnIdentifiers(new Object[] {});
    setStatus("Siap membuat laporan...");
    cmbReportType.setSelectedIndex(0);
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
