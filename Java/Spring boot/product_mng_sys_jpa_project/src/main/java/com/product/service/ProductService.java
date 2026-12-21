
package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.entity.Product;
import com.product.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    // 1. Get all products
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // 2. Get product by name
    public Product getProductByName(String productName) {
        return productRepo.findByProductName(productName);
    }

    // 3. Get products by category
    public List<Product> getProductsByCategory(String category) {
        return productRepo.findByCategory(category);
    }

    // 4. Get products by brand
    public List<Product> getProductsByBrand(String brand) {
        return productRepo.findByBrand(brand);
    }

    // 5. Get products by price
    public List<Product> getProductsByPrice(double price) {
        return productRepo.findByPrice(price);
    }

    // 6. Get products with price greater than
    public List<Product> getProductsByMinimumPrice(double price) {
        return productRepo.findByPriceGreaterThan(price);
    }

    // 7. Get products with price less than
    public List<Product> getProductsByMaximumPrice(double price) {
        return productRepo.findByPriceLessThan(price);
    }

    // 8. Get products within price range
    public List<Product> getProductsByPriceRange(double min, double max) {
        return productRepo.findByPriceBetween(min, max);
    }

    // 9. Get products with quantity greater than
    public List<Product> getProductsByMinimumQuantity(int quantity) {
        return productRepo.findByQuantityGreaterThan(quantity);
    }

    // 10. Get products by category and brand
    public List<Product> getProductsByCategoryAndBrand(String category, String brand) {
        return productRepo.findByCategoryAndBrand(category, brand);
    }

    // 11. Search products by name
    public List<Product> searchProductsByName(String productName) {
        return productRepo.findByProductNameContainingIgnoreCase(productName);
    }

    // 12. Get top 5 expensive products
    public List<Product> getTop5ExpensiveProducts() {
        return productRepo.findTop5ByOrderByPriceDesc();
    }

    // 13. Sort products by price ascending
    public List<Product> getProductsByPriceAsc() {
        return productRepo.findAllByOrderByPriceAsc();
    }

    // 14. Get products by rating
    public List<Product> getProductsByRating(double rating) {
        return productRepo.findByRatingGreaterThan(rating);
    }

    // 15. Sort products by quantity descending
    public List<Product> getProductsByQuantityDesc() {
        return productRepo.findAllByOrderByQuantityDesc();
    }
}
