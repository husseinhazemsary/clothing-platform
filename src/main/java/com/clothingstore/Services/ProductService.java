package com.clothingstore.services;

import com.clothingstore.models.Product;
import com.clothingstore.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // creating or updating a product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // finding a product by id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // finding all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // deleting a product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // searching options
    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> getAvailableProducts() {
        return productRepository.findAvailableProducts();
    }

    public List<Product> getLowStockProducts(int threshold) {
        return productRepository.findLowStockProducts(threshold);
    }

    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return productRepository.findByPriceBetween(min, max);
    }

    public List<String> getAllCategories() {
        return productRepository.findDistinctCategories();
    }

    public List<String> getAllBrands() {
        return productRepository.findDistinctBrands();
    }
}
