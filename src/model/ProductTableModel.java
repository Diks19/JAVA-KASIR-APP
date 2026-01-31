package model;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.Locale;
import java.text.NumberFormat;
import java.util.ArrayList;

public class ProductTableModel extends AbstractTableModel {

  private final String[] columns = {
      "Kode", "Nama", "Kategori", "Harga Beli", "Harga Jual", "Stok", "Satuan"
  };

  private List<Product> data = new ArrayList<>();

  public void setData(List<Product> data) {
    this.data = data;
    fireTableDataChanged();
  }

  public Product getProductAt(int row) {
    return data.get(row);
  }

  @Override
  public int getRowCount() {
    return data.size();
  }

  @Override
  public int getColumnCount() {
    return columns.length;
  }

  @Override
  public String getColumnName(int col) {
    return columns[col];
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());
    Product product = data.get(rowIndex);

    switch (columnIndex) {
      case 0:
        return product.getProductCode();
      case 1:
        return product.getProductName();
      case 2:
        if (product.getProductCategory() != null) {
          return product.getProductCategory().toString();
        } else {
          return "-";
        }
      case 3:
        return nf.format(product.getPurchasePrice()).replace("Rp", "Rp. ");
      case 4:
        return nf.format(product.getSellingPrice()).replace("Rp", "Rp. ");
      case 5:
        return product.getStock();
      case 6:
        return product.getUnit();
      default:
        return null;
    }
  }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    switch (columnIndex) {
      case 3:
      case 4:
        return java.math.BigDecimal.class;
      case 5:
        return Long.class;
      default:
        return String.class;
    }
  }
}
