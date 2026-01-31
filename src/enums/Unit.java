package enums;

public enum Unit {
  PCS("Pcs"),
  KG("Kg"),
  L("Liter"),
  DUS("Dus");

  private final String label;

  Unit(String label) {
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
