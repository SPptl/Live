package com.course.inventory.service;
import java.util.Map;
import java.util.HashMap;

import com.course.inventory.exception.DuplicateProductException;
import com.course.inventory.exception.InsufficientStockException;
import com.course.inventory.exception.ProductNotFoundException;
import com.course.inventory.model.Product;

public class Inventory {
    private final Map<String, Product> productInventory = new HashMap<>();

    public void addProduct(Product product)throws DuplicateProductException {
        if(productInventory.containsKey(product.getProductId())){
            throw new DuplicateProductException("Product already exists in inventory.");
        }
        productInventory.put(product.getProductId(),product);
        System.out.println("Poduct added to inventory.");
    }
    public Product getProduct(String productId) throws ProductNotFoundException {
        if(!productInventory.containsKey(productId)){
            throw new ProductNotFoundException("Product not found in the Inventory.");
        }
        System.out.println("Product retrieved from inventory.");
        return productInventory.get(productId);
    }
    public void updateStock(String productId, int quantity) throws ProductNotFoundException, InsufficientStockException {
        if(!productInventory.containsKey(productId)){
            throw new ProductNotFoundException("Product not exists in Inventory");
        }if(getProduct(productId).getProductQuantity() < 0){
            throw new InsufficientStockException("Product quantity insuffecient.");
        }getProduct(productId).setQuantity(quantity);
    }
}
