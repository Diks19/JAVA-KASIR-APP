package model;

import java.math.BigDecimal;

public class TransactionDetail {
  private long idDetailTransaction;
  private Transaction transaction;
  private Product product;
  private BigDecimal price;
  private long quantity;
  private BigDecimal subTotal;

  public TransactionDetail() {
  }

  public TransactionDetail(Product product, BigDecimal price, long quantity, BigDecimal subTotal) {
    this.product = product;
    this.price = price;
    this.quantity = quantity;
    this.subTotal = subTotal;
  }

  public long getIdDetailTransaction() {
    return idDetailTransaction;
  }

  public void setIdDetailTransaction(long idDetailTransaction) {
    this.idDetailTransaction = idDetailTransaction;
  }

  public Transaction getTransaction() {
    return transaction;
  }

  public void setTransaction(Transaction transaction) {
    this.transaction = transaction;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(Product product) {
    this.product = product;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public long getQuantity() {
    return quantity;
  }

  public void setQuantity(long quantity) {
    this.quantity = quantity;
  }

  public BigDecimal getSubTotal() {
    return subTotal;
  }

  public void setSubTotal(BigDecimal subTotal) {
    this.subTotal = subTotal;
  }
}
