package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class ExportUtil {
  private static final String EXPORT_DIR = "laporan_export";
  private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

  public static void ensureExportDirExists() {
    File dir = new File(EXPORT_DIR);
    if (!dir.exists()) {
      dir.mkdir();
    }
  }

  public static String exportToCSV(String reportName, String[] headers, List<String[]> data) throws IOException {
    ensureExportDirExists();

    String timestamp = LocalDateTime.now().format(dateTimeFormatter);
    String filename = String.format("%s/%s_%s.csv", EXPORT_DIR, reportName, timestamp);

    try (FileWriter writer = new FileWriter(filename)) {
      for (int i = 0; i < headers.length; i++) {
        writer.append(escapeCSV(headers[i]));
        if (i < headers.length - 1) {
          writer.append(",");
        }
      }
      writer.append("\n");

      for (String[] row : data) {
        for (int i = 0; i < row.length; i++) {
          writer.append(escapeCSV(row[i]));
          if (i < row.length - 1) {
            writer.append(",");
          }
        }
        writer.append("\n");
      }
    }

    return filename;
  }

  public static String exportToExcel(String reportName, String[] headers, List<String[]> data) throws IOException {
    ensureExportDirExists();

    String timestamp = LocalDateTime.now().format(dateTimeFormatter);
    String filename = String.format("%s/%s_%s.xlsx", EXPORT_DIR, reportName, timestamp);
    try (Workbook workbook = new XSSFWorkbook()) {
      Sheet sheet = workbook.createSheet("Sheet1");

      int rowIdx = 0;
      Row headerRow = sheet.createRow(rowIdx++);
      for (int i = 0; i < headers.length; i++) {
        Cell c = headerRow.createCell(i);
        c.setCellValue(headers[i]);
      }

      for (String[] rowData : data) {
        Row r = sheet.createRow(rowIdx++);
        for (int i = 0; i < rowData.length; i++) {
          Cell c = r.createCell(i);
          c.setCellValue(rowData[i] == null ? "" : rowData[i]);
        }
      }

      for (int i = 0; i < headers.length; i++) {
        sheet.autoSizeColumn(i);
      }

      try (FileOutputStream fos = new FileOutputStream(filename)) {
        workbook.write(fos);
      }
    }

    return filename;
  }

  public static String exportToPDF(String reportName, String[] headers, List<String[]> data) throws IOException {
    ensureExportDirExists();
    String timestamp = LocalDateTime.now().format(dateTimeFormatter);
    String filename = String.format("%s/%s_%s.pdf", EXPORT_DIR, reportName, timestamp);

    Document document = new Document(PageSize.A4.rotate());
    try {
      PdfWriter.getInstance(document, new FileOutputStream(filename));
      document.open();

      Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
      Paragraph title = new Paragraph(reportName, titleFont);
      title.setAlignment(Element.ALIGN_CENTER);
      document.add(title);

      document.add(new Paragraph("Tanggal Export: " + LocalDateTime.now().toString()));
      document.add(new Paragraph(" "));

      PdfPTable table = new PdfPTable(headers.length);
      table.setWidthPercentage(100);

      Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
      for (String h : headers) {
        PdfPCell cell = new PdfPCell(new Paragraph(h, headerFont));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
      }

      Font cellFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
      for (String[] row : data) {
        for (String col : row) {
          PdfPCell cell = new PdfPCell(new Paragraph(col == null ? "" : col, cellFont));
          cell.setHorizontalAlignment(Element.ALIGN_LEFT);
          table.addCell(cell);
        }
      }

      document.add(table);
    } catch (DocumentException | FileNotFoundException e) {
      throw new IOException(e);
    } finally {
      if (document.isOpen()) {
        document.close();
      }
    }

    return filename;
  }

  private static String escapeCSV(String value) {
    if (value == null) {
      return "";
    }
    if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
      return "\"" + value.replace("\"", "\"\"") + "\"";
    }
    return value;
  }
}
