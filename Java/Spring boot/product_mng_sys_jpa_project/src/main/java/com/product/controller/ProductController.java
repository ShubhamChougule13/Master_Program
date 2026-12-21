
package com.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.product.entity.Product;
import com.product.service.ProductService;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    // 1. Get all products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // 2. Get product by name
    @GetMapping("/product/name/{productName}")
    public Product getProductByName(@PathVariable String productName) {
        return productService.getProductByName(productName);
    }

    // 3. Get products by category
    @GetMapping("/products/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    // 4. Get products by brand
    @GetMapping("/products/brand/{brand}")
    public List<Product> getProductsByBrand(@PathVariable String brand) {
        return productService.getProductsByBrand(brand);
    }

    // 5. Get products by price
    @GetMapping("/products/price/{price}")
    public List<Product> getProductsByPrice(@PathVariable double price) {
        return productService.getProductsByPrice(price);
    }

    // 6. Get products with price greater than
    @GetMapping("/products/price-greater/{price}")
    public List<Product> getProductsByMinimumPrice(@PathVariable double price) {
        return productService.getProductsByMinimumPrice(price);
    }

    // 7. Get products with price less than
    @GetMapping("/products/price-less/{price}")
    public List<Product> getProductsByMaximumPrice(@PathVariable double price) {
        return productService.getProductsByMaximumPrice(price);
    }

    // 8. Get products within price range
    @GetMapping("/products/price-range/{min}/{max}")
    public List<Product> getProductsByPriceRange(
            @PathVariable double min, @PathVariable double max) {
        return productService.getProductsByPriceRange(min, max);
    }

    // 9. Get products with quantity greater than
    @GetMapping("/products/quantity-greater/{quantity}")
    public List<Product> getProductsByMinimumQuantity(@PathVariable int quantity) {
        return productService.getProductsByMinimumQuantity(quantity);
    }

    // 10. Get products by category and brand
    @GetMapping("/products/category/{category}/brand/{brand}")
    public List<Product> getProductsByCategoryAndBrand(
            @PathVariable String category, @PathVariable String brand) {
        return productService.getProductsByCategoryAndBrand(category, brand);
    }

    // 11. Search products by name
    @GetMapping("/products/search/{productName}")
    public List<Product> searchProductsByName(@PathVariable String productName) {
        return productService.searchProductsByName(productName);
    }

    // 12. Get top 5 expensive products
    @GetMapping("/products/top5-expensive")
    public List<Product> getTop5ExpensiveProducts() {
        return productService.getTop5ExpensiveProducts();
    }

    // 13. Sort products by price ascending
    @GetMapping("/products/sort-price")
    public List<Product> getProductsByPriceAsc() {
        return productService.getProductsByPriceAsc();
    }

    // 14. Get products by rating
    @GetMapping("/products/rating-greater/{rating}")
    public List<Product> getProductsByRating(@PathVariable double rating) {
        return productService.getProductsByRating(rating);
    }

    // 15. Sort products by quantity descending
    @GetMapping("/products/sort-quantity")
    public List<Product> getProductsByQuantityDesc() {
        return productService.getProductsByQuantityDesc();
    }
}
