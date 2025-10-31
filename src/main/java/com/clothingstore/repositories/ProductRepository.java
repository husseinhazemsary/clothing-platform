package main.java.com.clothingstore.repositories;

import com.clothingstore.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Find products by category
    List<Product> findByCategory(String category);
    
    // Find products by brand
    List<Product> findByBrand(String brand);
    
    // Find products by name containing keyword
    List<Product> findByNameContainingIgnoreCase(String keyword);
    
    // Find products by category and brand
    List<Product> findByCategoryAndBrand(String category, String brand);
    
    // Find products within price range
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    // Find products in stock
    List<Product> findByStockQuantityGreaterThan(Integer quantity);
    
    // Find available products (stock > 0)
    @Query("SELECT p FROM Product p WHERE p.stockQuantity > 0")
    List<Product> findAvailableProducts();
    
    // Find products by size
    List<Product> findBySize(String size);
    
    // Find products by color
    List<Product> findByColor(String color);
    
    // Find products by size and color
    List<Product> findBySizeAndColor(String size, String color);
    
    // Find products by category with stock
    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.stockQuantity > 0")
    List<Product> findAvailableProductsByCategory(@Param("category") String category);
    
    // Search products (name, description, category, brand)
    @Query("SELECT p FROM Product p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(@Param("keyword") String keyword);
    
    // Find low stock products 
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= :threshold")
    List<Product> findLowStockProducts(@Param("threshold") Integer threshold);
    
    // Find products by price less than
    List<Product> findByPriceLessThan(BigDecimal maxPrice);
    
    // Find products by price greater than
    List<Product> findByPriceGreaterThan(BigDecimal minPrice);
    
    // Get distinct categories
    @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category")
    List<String> findDistinctCategories();
    
    // Get distinct brands
    @Query("SELECT DISTINCT p.brand FROM Product p ORDER BY p.brand")
    List<String> findDistinctBrands();
    
    // Get distinct sizes
    @Query("SELECT DISTINCT p.size FROM Product p ORDER BY p.size")
    List<String> findDistinctSizes();
    
    // Get distinct colors
    @Query("SELECT DISTINCT p.color FROM Product p ORDER BY p.color")
    List<String> findDistinctColors();
    
    // Find top products 
    List<Product> findTop10ByOrderByIdDesc();
    
    // Count products by category
    Long countByCategory(String category);
}
