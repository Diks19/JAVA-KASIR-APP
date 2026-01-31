package controller;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.List;

import enums.MessageType;
import model.ReportDAO;
import model.ExportUtil;
import view.ReportView;

public class ReportController {
  private ReportView view;
  private ReportDAO reportDAO = new ReportDAO();

  public ReportController(ReportView view) {
    this.view = view;
    addAction();
  }

  private void addAction() {
    view.addGenerateListener(e -> generateReport());
    view.addResetListener(e -> view.clearPreview());
  }

  private void generateReport() {
    String reportType = view.getSelectedReportType();
    String exportFormat = view.getSelectedExportFormat();

    if (reportType.equals("-- Pilih Laporan --")) {
      view.showMessage("Pilih jenis laporan terlebih dahulu!", MessageType.WARNING);
      return;
    }

    try {
      view.setStatus("Sedang mengambil data...");

      String[] headers = null;
      List<String[]> data = null;
      String reportName = "";

      switch (reportType) {
        case "Laporan Penjualan Harian":
          reportName = "Penjualan Harian";
          headers = new String[] { "Tanggal", "Transaksi", "Total Omset", "Tunai", "Kasbon" };
          data = reportDAO.getDailySalesReport();
          break;

        case "Laporan Penjualan Bulanan":
          reportName = "Penjualan Bulanan";
          headers = new String[] { "Bulan", "Transaksi", "Total Omset", "Tunai", "Kasbon" };
          data = reportDAO.getMonthlySalesReport();
          break;

        case "Laporan Produk Terlaris": 
          reportName = "Produk Terlaris";
          headers = new String[] { "Kode", "Nama Produk", "Terjual", "Sisa Stok", "Kontribusi Omset" };
          data = reportDAO.getTopSellingProducts();
          break;

        case "Laporan Stok Menipis":
          reportName = "Stok Menipis";
          headers = new String[] { "Kode", "Nama Produk", "Sisa Stok", "Satuan", "Status" };
          data = reportDAO.getLowStockReport();
          break;

        case "Laporan Pengeluaran":
          reportName = "Pengeluaran Toko";
          headers = new String[] { "Tanggal", "Keterangan", "Jumlah" };
          data = reportDAO.getExpenseReport();
          break;

        case "Laporan Piutang (Kasbon)":
          reportName = "Piutang Pelanggan";
          headers = new String[] { "ID", "Nama Pelanggan", "Jml Transaksi", "Total Hutang" };
          data = reportDAO.getDebtReport();
          break;
      }

      if (data == null || data.isEmpty()) {
        view.showMessage("Data kosong untuk laporan ini.", MessageType.WARNING);
        view.clearPreview();
        return;
      }

      view.setPreviewData(headers, data);

      String exportedFile = exportReport(reportName, headers, data, exportFormat);
      view.setStatus("Berhasil diexport: " + exportedFile);

      openFile(exportedFile);

    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Error: " + e.getMessage(), MessageType.ERROR);
      view.setStatus("Gagal memproses laporan.");
    }
  }

  private String exportReport(String reportName, String[] headers, List<String[]> data, String format)
      throws Exception {
    return switch (format) {
      case "Excel (.xlsx)" -> ExportUtil.exportToExcel(reportName, headers, data);
      case "CSV (.csv)" -> ExportUtil.exportToCSV(reportName, headers, data);
      case "PDF (.pdf)" -> ExportUtil.exportToPDF(reportName, headers, data);
      default -> throw new IllegalArgumentException("Format tidak dikenali");
    };
  }

  private void openFile(String path) {
    try {
      if (Desktop.isDesktopSupported()) {
        Desktop.getDesktop().open(new File(path));
      }
    } catch (IOException e) {
      System.err.println("Gagal buka file: " + e.getMessage());
    }
  }
}
