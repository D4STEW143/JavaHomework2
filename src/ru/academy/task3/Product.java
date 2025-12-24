package ru.academy.task3;

import java.util.Objects;

public class Product extends Money{
    private String productName;
    private String productType;

    public Product(String productName, String productType, String currencyName, int integerPart, int fractionalPart) {
        super(currencyName);
        this.productName = productName;
        this.productType = productType;
        this.setIntegerPart(integerPart);
        this.setFractionalPart(fractionalPart);
    }

    public double reducePrice(double howMuch){
        return Double.parseDouble("%s.%s".formatted(getIntegerPart(), getFractionalPart())) - howMuch;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductType() {
        return productType;
    }

    protected void setProductName(String productName) {
        this.productName = productName;
    }

    protected void setProductType(String productType) {
        this.productType = productType;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Product product)) return false;
        if (!super.equals(object)) return false;
        return Objects.equals(productName, product.productName) && Objects.equals(productType, product.productType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), productName, productType);
    }

    @Override
    public String toString() {
        return "Название продукта: %s, тип продукта: %s. Стоимость: %s".formatted(productName, productType, super.toString());
    }
}
