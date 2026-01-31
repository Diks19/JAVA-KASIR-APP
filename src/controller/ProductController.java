package controller;

import javax.swing.DefaultComboBoxModel;

import enums.MessageType;
import model.Product;
import model.ProductCategory;
import model.ProductCategoryDAO;
import model.ProductDAO;

import view.ProductView;

public class ProductController {
  private ProductView view;
  private ProductCategoryDAO productCategoryDAO = new ProductCategoryDAO();
  private ProductDAO productDAO = new ProductDAO();

  public ProductController(ProductView view) {
    this.view = view;

    addAction();
    loadCategories();

    reset();
  }

  private void store() {
    try {
      Product p = view.getFormData();
      productDAO.create(p);

      view.showMessage("Berhasil Menyimpan Data!", MessageType.INFO);
      reset();
    } catch (Exception e) {
      view.showMessage("Gagal Menyimpan Data: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void edit() {
    try {
      Product p = view.getFormData();
      productDAO.update(p);

      view.showMessage("Berhasil Mengubah Data!", MessageType.INFO);
      reset();
    } catch (Exception e) {
      view.showMessage("Gagal Mengubah Data: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void destroy() {
    try {
      Product p = view.getFormData();
      productDAO.delete(p.getIdProduct());

      view.showMessage("Berhasil Menghapus Data!", MessageType.WARNING);
      reset();
    } catch (Exception e) {
      view.showMessage("Gagal Menghapus Data: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void search() {
    String sq = view.getSearchQuery();

    try {
      view.tableModel.setData(productDAO.search(sq));

      if (sq.equals("")) {
        view.btnReset.setEnabled(false);
      } else {
        view.btnReset.setEnabled(true);
      }

    } catch (Exception e) {
      view.showMessage("Gagal Mencari Data: " + e.getMessage(), MessageType.ERROR);
    }

  }

  private void reset() {
    view.resetForm();
    view.txtSearch.setText("");

    view.btnSave.setEnabled(true);
    view.btnUpdate.setEnabled(false);
    view.btnDel.setEnabled(false);
    view.btnReset.setEnabled(false);

    view.tableProduct.clearSelection();
    loadTable();
    view.txtSearch.requestFocus();
  }

  private void loadCategories() {
    DefaultComboBoxModel<ProductCategory> model = new DefaultComboBoxModel<>();
    try {
      for (ProductCategory productCategory : productCategoryDAO.getAll()) {
        model.addElement(productCategory);
      }
      view.cmbProductCategory.setModel(model);
    } catch (Exception e) {
      view.showMessage("Gagal Memuat Data: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void loadTable() {
    try {
      view.tableModel.setData(productDAO.getAll());
    } catch (Exception e) {
      view.showMessage("Gagal Memuat Data: " + e.getMessage(), MessageType.ERROR);
    }
  }

  private void addAction() {
    view.btnSearch.addActionListener(e -> search());
    view.btnSave.addActionListener(e -> store());
    view.btnUpdate.addActionListener(e -> edit());
    view.btnDel.addActionListener(e -> destroy());
    view.btnReset.addActionListener(e -> reset());

    view.tableProduct.getSelectionModel().addListSelectionListener(e -> {
      if (!e.getValueIsAdjusting()) {
        int row = view.tableProduct.getSelectedRow();
        if (row < 0)
          return;
        Product p = view.tableModel.getProductAt(row);

        view.setFormData(p);
        view.btnSave.setEnabled(false);
        view.btnUpdate.setEnabled(true);
        view.btnDel.setEnabled(true);
        view.btnReset.setEnabled(true);
      }
    });
  }
}