package enums;

public enum PaymentType {
  CASH("Tunai"),
  DEBT("Kasbon");

  private final String label;

  PaymentType(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }

  @Override
  public String toString() {
    return label;
  }
}
