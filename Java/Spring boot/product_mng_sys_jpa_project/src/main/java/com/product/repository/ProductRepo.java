
package com.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

    // 1. Find product by name
    Product findByProductName(String productName);

    // 2. Find products by category
    List<Product> findByCategory(String category);

    // 3. Find products by brand
    List<Product> findByBrand(String brand);

    // 4. Find products by price
    List<Product> findByPrice(double price);

    // 5. Find products by quantity
    List<Product> findByQuantity(int quantity);

    // 6. Find products with price greater than
    List<Product> findByPriceGreaterThan(double price);

    // 7. Find products with price less than
    List<Product> findByPriceLessThan(double price);

    // 8. Find products within price range
    List<Product> findByPriceBetween(double min, double max);

    // 9. Find products with quantity greater than
    List<Product> findByQuantityGreaterThan(int quantity);

    // 10. Find products by category and brand
    List<Product> findByCategoryAndBrand(String category, String brand);

    // 11. Search product by name
    List<Product> findByProductNameContainingIgnoreCase(String productName);

    // 12. Find top 5 expensive products
    List<Product> findTop5ByOrderByPriceDesc();

    // 13. Sort products by price ascending
    List<Product> findAllByOrderByPriceAsc();

    // 14. Find products by rating greater than
    List<Product> findByRatingGreaterThan(double rating);

    // 15. Sort products by quantity descending
    List<Product> findAllByOrderByQuantityDesc();
}
