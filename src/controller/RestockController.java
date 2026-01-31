package controller;

import java.util.List;

import enums.MessageType;
import model.Product;
import model.ProductDAO;
import model.RestockDAO;
import view.RestockView;

public class RestockController {
  private RestockView view;
  private RestockDAO restockDAO = new RestockDAO();
  private ProductDAO productDAO = new ProductDAO();

  public RestockController(RestockView view) {
    this.view = view;
    addAction();
  }

  private void addAction() {
    view.addSearchListener(e -> searchProduct());
    view.btnSave.addActionListener(e -> saveRestock());
  }

  private void searchProduct() {
    String keyword = view.getSearchKeyword();
    if (keyword.isEmpty())
      return;

    try {
      Product product = productDAO.getProduct(keyword);

      if (product == null) {
        List<Product> searchResults = productDAO.search(keyword);
        if (!searchResults.isEmpty()) {
          product = searchResults.get(0);
        }
      }

      if (product != null) {
        view.setProductInfo(
            product.getIdProduct(),
            product.getProductName(),
            product.getStock());
      } else {
        view.showMessage("Produk tidak ditemukan!", MessageType.ERROR);
      }
    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Error Database: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void saveRestock() {
    try {
      int qty = view.getInputQty();
      String note = view.getInputNote();

      if (qty <= 0) {
        view.showMessage("Jumlah stok harus angka lebih dari 0!", MessageType.WARNING);
        return;
      }

      long idProduct = view.getSelectedProductId();
      if (idProduct == 0) {
        view.showMessage("Pilih produk terlebih dahulu!", MessageType.WARNING);
        return;
      }

      restockDAO.addStock(idProduct, qty, note);

      view.showMessage("Stok Berhasil Ditambahkan!", MessageType.INFO);
      view.resetForm();

    } catch (Exception e) {
      e.printStackTrace();
      view.showMessage("Gagal Menambah Stok: " + e.getMessage(), MessageType.ERROR);
    }
  }
}