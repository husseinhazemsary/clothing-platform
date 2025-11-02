package com.clothingstore.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.Product;
import com.clothingstore.repositories.ProductRepository;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /** ✅ Create or update a product */
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    /** ✅ Get product by UUID */
    public Optional<Product> getProductById(UUID id) {
        return productRepository.findById(id);
    }

    /** ✅ Get all products */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /** ✅ Delete product by UUID */
    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }

    /** ✅ Search products by keyword (name, category, description, brand) */
    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }

    /** ✅ Filter by category */
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    /** ✅ Get all available (in-stock) products */
    public List<Product> getAvailableProducts() {
        return productRepository.findAvailableProducts();
    }

    /** ✅ Get products with low stock (below threshold) */
    public List<Product> getLowStockProducts(int threshold) {
        return productRepository.findLowStockProducts(threshold);
    }

    /** ✅ Filter by price range */
    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return productRepository.findByPriceBetween(min, max);
    }

    /** ✅ Get all distinct categories */
    public List<String> getAllCategories() {
        return productRepository.findDistinctCategories();
    }

    /** ✅ Get all distinct brands */
    public List<String> getAllBrands() {
        return productRepository.findDistinctBrands();
    }
}
