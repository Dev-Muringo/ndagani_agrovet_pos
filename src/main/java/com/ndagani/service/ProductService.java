package com.ndagani.service;

import com.ndagani.dao.ProductDAO;
import com.ndagani.model.Product;
import java.util.List;
import java.util.ArrayList;
import java.sql.SQLException;

public class ProductService {
    private final ProductDAO productDAO = new ProductDAO();
    //GET ALL PRODUCTS
    public List<Product> getAllProducts() {
    return productDAO.getAllProducts();
}
//GET BY ID
public Product getProductById(int productId) {
    return productDAO.getProductById(productId);
}

//VALIDATE ADD AND UPDATE PRODUCT

private void validateProduct(Product product) {

    if (product.getName() == null || product.getName().trim().isEmpty()) {
        throw new IllegalArgumentException("Product name is required.");
    }

    if (product.getCategory() == null || product.getCategory().trim().isEmpty()) {
        throw new IllegalArgumentException("Product category is required.");
    }

    if (product.getUnitPrice() == null ||
            product.getUnitPrice().compareTo(java.math.BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException("Product price must be greater than zero.");
    }

    if (product.getStock() < 0) {
        throw new IllegalArgumentException("Stock cannot be negative.");
    }

    if (product.getReorderLevel() < 0) {
        throw new IllegalArgumentException("Reorder level cannot be negative.");
    }
}

public void addProduct(Product product) {
    validateProduct(product);
    productDAO.addProduct(product);
}

public void updateProduct(Product product) {
    validateProduct(product);
    productDAO.updateProduct(product);
}

        // UPDATE PRODUCT PRICE FROM HEAD OFFICE
public void updateProductPrice(int productId, java.math.BigDecimal newPrice) {

    if (productId <= 0) {
        throw new IllegalArgumentException("Invalid product ID.");
    }

    if (newPrice == null || newPrice.compareTo(java.math.BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException("Price must be greater than zero.");
    }

    Product product = productDAO.getProductById(productId);

    if (product == null) {
        throw new IllegalArgumentException("Product not found.");
    }

    product.setUnitPrice(newPrice);

    updateProduct(product);
} 
    
public void deleteProduct(int productId) {

    if (productId <= 0) {
        throw new IllegalArgumentException("Invalid product ID.");
    }

    productDAO.deleteProduct(productId);
}
public List<Product> searchProducts(String keyword) {

    if (keyword == null || keyword.trim().isEmpty()) {
        throw new IllegalArgumentException("Search keyword is required.");
    }

    try {
        return productDAO.searchProducts(keyword.trim());

    } catch (SQLException e) {
        throw new RuntimeException("Unable to search products.", e);
    }
}
public List<Product> getLowStockProducts() {

    List<Product> allProducts = productDAO.getAllProducts();
    List<Product> lowStockProducts = new ArrayList<>();

    for (Product product : allProducts) {

        if (product.getStock() <= product.getReorderLevel()) {
            lowStockProducts.add(product);
        }
    }

    return lowStockProducts;
}
}
