package view;

import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import enums.MessageType;

public class ExpenseView extends JPanel {
  private JTextField txtDesc;
  private JTextField txtAmount;

  public JButton btnSave;

  private JTable tableExpense;
  private DefaultTableModel tableModel;

  private NumberFormat currencyFormat = NumberFormat
      .getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());
  private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");

  public ExpenseView() {
    setLayout(new BorderLayout());

    // BAGIAN KIRI: FORM INPUT
    JPanel formPanel = new JPanel(new GridBagLayout());
    formPanel.setBorder(BorderFactory.createTitledBorder("Input Pengeluaran Baru"));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 10, 5, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.anchor = GridBagConstraints.NORTH;
    gbc.weightx = 1.0;

    gbc.gridx = 0;
    gbc.gridy = 0;
    formPanel.add(new JLabel("Keterangan:"), gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    txtDesc = new JTextField();
    txtDesc.setPreferredSize(new Dimension(200, 30));
    formPanel.add(txtDesc, gbc);

    gbc.gridx = 0;
    gbc.gridy = 2;
    formPanel.add(new JLabel("Nominal (Rp):"), gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    txtAmount = new JTextField();
    txtAmount.setPreferredSize(new Dimension(200, 30));
    formPanel.add(txtAmount, gbc);

    gbc.gridx = 0;
    gbc.gridy = 4;
    gbc.insets = new Insets(15, 10, 5, 10);
    btnSave = new JButton("Simpan (Enter) 💾");
    btnSave.setBackground(new Color(231, 76, 60));
    btnSave.setForeground(Color.WHITE);
    btnSave.setFont(new Font("SansSerif", Font.BOLD, 12));
    btnSave.setPreferredSize(new Dimension(200, 40));
    formPanel.add(btnSave, gbc);

    gbc.gridx = 0;
    gbc.gridy = 5;
    gbc.weighty = 1.0;
    formPanel.add(new JPanel(), gbc);

    // BAGIAN KANAN: TABEL DATA
    String[] tableColumns = { "ID", "Keterangan", "Jumlah", "Tanggal" };
    tableModel = new DefaultTableModel(tableColumns, 0) {
      @Override
      public boolean isCellEditable(int row, int col) {
        return false;
      }
    };

    tableExpense = new JTable(tableModel);
    tableExpense.setRowHeight(25);

    JScrollPane scrollTable = new JScrollPane(tableExpense);
    scrollTable.setBorder(BorderFactory.createTitledBorder("Riwayat Pengeluaran Hari Ini"));

    JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, scrollTable);
    splitPane.setDividerLocation(300);
    splitPane.setOneTouchExpandable(true);

    add(splitPane, BorderLayout.CENTER);
  }

  public String getDescriptionInput() {
    return txtDesc.getText().trim();
  }

  public BigDecimal getAmountInput() {
    String text = txtAmount.getText().trim();
    if (text.isEmpty())
      return null;
    try {
      return new BigDecimal(text);
    } catch (NumberFormatException e) {
      return null;
    }
  }

  public void addSaveListener(java.awt.event.ActionListener l) {
    btnSave.addActionListener(l);
    txtAmount.addActionListener(l);
  }

  public void clearForm() {
    txtDesc.setText("");
    txtAmount.setText("");
    txtDesc.requestFocus();
  }

  public void setExpenseList(List<Object[]> dataList) {
    tableModel.setRowCount(0);
    for (Object[] row : dataList) {

      String formattedAmount = currencyFormat.format((BigDecimal) row[2]);

      String formattedDate = "-";
      if (row[3] != null && row[3] instanceof java.util.Date) {
        formattedDate = dateFormat.format(row[3]);
      }

      tableModel.addRow(new Object[] {
          row[0],
          row[1],
          formattedAmount,
          formattedDate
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