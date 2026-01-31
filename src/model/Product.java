package model;

import java.math.BigDecimal;

import enums.Unit;

public class Product {
  private long idProduct;
  private String productCode;
  private ProductCategory productCategory;
  private String productName;
  private BigDecimal purchasePrice;
  private BigDecimal sellingPrice;
  private long stock;
  private Unit unit;

  public Product() {
  };

  public Product(long idProduct, String productCode, ProductCategory productCategory, String productName,
      BigDecimal purchasePrice, BigDecimal sellingPrice, long stock, Unit unit) {
    this.idProduct = idProduct;
    this.productCode = productCode;
    this.productCategory = productCategory;
    this.productName = productName;
    this.purchasePrice = purchasePrice;
    this.sellingPrice = sellingPrice;
    this.stock = stock;
    this.unit = unit;
  }

  public long getIdProduct() {
    return idProduct;
  }

  public void setIdProduct(long idProduct) {
    this.idProduct = idProduct;
  }

  public String getProductCode() {
    return productCode;
  }

  public void setProductCode(String productCode) {
    this.productCode = productCode;
  }

  public ProductCategory getProductCategory() {
    return productCategory;
  }

  public void setProductCategory(ProductCategory productCategory) {
    this.productCategory = productCategory;
  }

  public String getProductName() {
    return productName;
  }

  public void setProductName(String productName) {
    this.productName = productName;
  }

  public BigDecimal getPurchasePrice() {
    return purchasePrice;
  }

  public void setPurchasePrice(BigDecimal purchasePrice) {
    this.purchasePrice = purchasePrice;
  }

  public BigDecimal getSellingPrice() {
    return sellingPrice;
  }

  public void setSellingPrice(BigDecimal sellingPrice) {
    this.sellingPrice = sellingPrice;
  }

  public long getStock() {
    return stock;
  }

  public void setStock(long stock) {
    this.stock = stock;
  }

  public Unit getUnit() {
    return unit;
  }

  public void setUnit(Unit unit) {
    this.unit = unit;
  }
}