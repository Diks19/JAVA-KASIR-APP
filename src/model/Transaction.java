package model;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

import enums.PaymentType;

public class Transaction {
  private long idTransaction;
  private String customerName;
  private LocalDateTime transactionDate;
  private BigDecimal totalAmount;
  private BigDecimal paidAmount;
  private BigDecimal changeAmount;
  private PaymentType paymentType;

  private List<TransactionDetail> details = new ArrayList<>();

  public Transaction() {
  }

  public Transaction(LocalDateTime transactionDate, BigDecimal totalAmount, BigDecimal paidAmount,
      BigDecimal changeAmount, PaymentType paymentType) {
    this.transactionDate = transactionDate;
    this.totalAmount = totalAmount;
    this.paidAmount = paidAmount;
    this.changeAmount = changeAmount;
    this.paymentType = paymentType;
  }

  public long getIdTransaction() {
    return idTransaction;
  }

  public void setIdTransaction(long idTransaction) {
    this.idTransaction = idTransaction;
  }

  public String getCustomerName() {
    return customerName;
  }

  public void setCustomerName(String customerName) {
    this.customerName = customerName;
  }

  public LocalDateTime getTransactionDate() {
    return transactionDate;
  }

  public void setTransactionDate(LocalDateTime transactionDate) {
    this.transactionDate = transactionDate;
  }

  public BigDecimal getTotalAmount() {
    return totalAmount;
  }

  public void setTotalAmount(BigDecimal totalAmount) {
    this.totalAmount = totalAmount;
  }

  public BigDecimal getPaidAmount() {
    return paidAmount;
  }

  public void setPaidAmount(BigDecimal paidAmount) {
    this.paidAmount = paidAmount;
  }

  public BigDecimal getChangeAmount() {
    return changeAmount;
  }

  public void setChangeAmount(BigDecimal changeAmount) {
    this.changeAmount = changeAmount;
  }

  public PaymentType getPaymentType() {
    return paymentType;
  }

  public void setPaymentType(PaymentType paymentType) {
    this.paymentType = paymentType;
  }

  public List<TransactionDetail> getDetails() {
    return details;
  }

  public void setDetails(List<TransactionDetail> details) {
    this.details = details;
  }

  public void addDetail(TransactionDetail detail) {
    this.details.add(detail);
    detail.setTransaction(this);
  }
}
