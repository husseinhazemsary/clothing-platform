package com.clothingstore.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.clothingstore.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

    // ✅ Category, brand, name
    List<Product> findByCategory(String category);
    List<Product> findByBrand(String brand);
    List<Product> findByNameContainingIgnoreCase(String keyword);
    List<Product> findByCategoryAndBrand(String category, String brand);

    // ✅ Price range queries
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    List<Product> findByPriceLessThan(BigDecimal maxPrice);
    List<Product> findByPriceGreaterThan(BigDecimal minPrice);

    // ✅ Stock-based queries
    List<Product> findByStockQuantityGreaterThan(Integer quantity);

    @Query("SELECT p FROM Product p WHERE p.stockQuantity > 0")
    List<Product> findAvailableProducts();

    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.stockQuantity > 0")
    List<Product> findAvailableProductsByCategory(@Param("category") String category);

    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= :threshold")
    List<Product> findLowStockProducts(@Param("threshold") Integer threshold);

    // ✅ Size, color
    List<Product> findBySize(String size);
    List<Product> findByColor(String color);
    List<Product> findBySizeAndColor(String size, String color);

    // ✅ Search across multiple fields
    @Query("""
        SELECT p FROM Product p WHERE 
        LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
        LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    List<Product> searchProducts(@Param("keyword") String keyword);

    // ✅ Distinct attributes for filters
    @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category")
    List<String> findDistinctCategories();

    @Query("SELECT DISTINCT p.brand FROM Product p ORDER BY p.brand")
    List<String> findDistinctBrands();

    @Query("SELECT DISTINCT p.size FROM Product p ORDER BY p.size")
    List<String> findDistinctSizes();

    @Query("SELECT DISTINCT p.color FROM Product p ORDER BY p.color")
    List<String> findDistinctColors();

    // ✅ Miscellaneous
    List<Product> findTop10ByOrderByIdDesc();
    Long countByCategory(String category);
}
