package model;

public class ProductCategory {
  private long idProductCategory;
  private String productCategory;

  public ProductCategory() {
  }

  public ProductCategory(long idProductCategory, String productCategory) {
    this.idProductCategory = idProductCategory;
    this.productCategory = productCategory;
  }

  public long getIdProductCategory() {
    return idProductCategory;
  }

  public void setIdProductCategory(long idProductCategory) {
    this.idProductCategory = idProductCategory;
  }

  public String getProductCategory() {
    return productCategory;
  }

  public void setProductCategory(String productCategory) {
    this.productCategory = productCategory;
  }

  @Override
  public String toString() {
    return productCategory;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }

    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }

    ProductCategory other = (ProductCategory) obj;
    return this.idProductCategory == other.idProductCategory;
  }

  @Override
  public int hashCode() {
    return java.util.Objects.hash(idProductCategory);
  }
}
