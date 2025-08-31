package com.course.inventory.model;

public class Product {
    private final String ProductId;
    private int ProductQuantity;

    public Product(String productId, int ProductQuantity){
        if(ProductQuantity < 0) throw new IllegalArgumentException("Product Quantity cannot be negative.");
        if(ProductQuantity == 0) throw new IllegalArgumentException("Product Quantity cannot be null");
        this.ProductId = productId;
        this.ProductQuantity = ProductQuantity;
    }
    public void setQuantity(int ProductQuantity){
        if(ProductQuantity < 0) throw new IllegalArgumentException();
        this.ProductQuantity += ProductQuantity;
    }
    public String getProductId(){
        return ProductId;
    }
    public int getProductQuantity(){
        return ProductQuantity;
    }
    public String toString() {
        return "Product{" +
                "ProductQuantity=" + ProductQuantity +
                ", ProductId='" + ProductId + '\'' +
                '}';
    }
}
