package view;

import java.awt.*;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import enums.MessageType;
import model.Transaction;
import model.TransactionDetail;

public class HistoryView extends JPanel {
    private JTable tableTransaction;
    private DefaultTableModel modelTransaction;

    private JTable tableDetail;
    private DefaultTableModel modelDetail;

    public JButton btnRefresh;

    private final NumberFormat currencyFormat = NumberFormat
            .getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public HistoryView() {
        setLayout(new BorderLayout(10, 10));

        // PANEL ATAS
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnRefresh = new JButton("Refresh Data 🔄");
        topPanel.add(new JLabel("Riwayat Transaksi"));
        topPanel.add(btnRefresh);
        add(topPanel, BorderLayout.NORTH);

        // TABEL TRANSAKSI (MASTER)
        String[] transCols = { "ID", "Pelanggan", "Tanggal", "Tipe Bayar", "Total", "Dibayar", "Kembali" };
        modelTransaction = new DefaultTableModel(transCols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tableTransaction = new JTable(modelTransaction);
        tableTransaction.setRowHeight(25);

        JScrollPane scrollTrans = new JScrollPane(tableTransaction);
        scrollTrans.setBorder(BorderFactory.createTitledBorder("Daftar Transaksi"));

        // TABEL DETAIL (RINCIAN)
        String[] detailCols = { "Kode", "Nama Barang", "Harga", "Qty", "Subtotal" };
        modelDetail = new DefaultTableModel(detailCols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tableDetail = new JTable(modelDetail);
        tableDetail.setRowHeight(25);

        JScrollPane scrollDetail = new JScrollPane(tableDetail);
        scrollDetail.setBorder(BorderFactory.createTitledBorder("Rincian Barang"));

        // SPLIT PANE
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollTrans, scrollDetail);
        splitPane.setResizeWeight(0.5);
        splitPane.setOneTouchExpandable(true);

        add(splitPane, BorderLayout.CENTER);
    }

    public void setTransactionData(List<Transaction> list) {
        modelTransaction.setRowCount(0);
        modelDetail.setRowCount(0);

        for (Transaction t : list) {
            modelTransaction.addRow(new Object[] {
                    t.getIdTransaction(),
                    t.getCustomerName(),
                    t.getTransactionDate().format(dateFormatter),
                    t.getPaymentType().toString(),
                    currencyFormat.format(t.getTotalAmount()),
                    currencyFormat.format(t.getPaidAmount()),
                    currencyFormat.format(t.getChangeAmount())
            });
        }
    }

    public void setDetailData(List<TransactionDetail> list) {
        modelDetail.setRowCount(0);
        for (TransactionDetail d : list) {
            modelDetail.addRow(new Object[] {
                    d.getProduct().getProductCode(),
                    d.getProduct().getProductName(),
                    currencyFormat.format(d.getPrice()),
                    d.getQuantity(),
                    currencyFormat.format(d.getSubTotal())
            });
        }
    }

    public long getSelectedTransactionId() {
        int row = tableTransaction.getSelectedRow();
        if (row == -1)
            return -1;

        return (long) tableTransaction.getValueAt(row, 0);
    }

    public void addSelectionListener(javax.swing.event.ListSelectionListener listener) {
        tableTransaction.getSelectionModel().addListSelectionListener(listener);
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