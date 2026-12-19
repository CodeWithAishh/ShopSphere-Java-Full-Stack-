package com.ecommerce.service;

import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository) {

        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Save product
    public Product saveProduct(Product product) {

        if (product.getCategory() != null &&
                product.getCategory().getId() != null) {

            Category category = categoryRepository
                    .findById(product.getCategory().getId())
                    .orElseThrow(() ->
                            new RuntimeException("Category not found"));

            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    // Update product
    public Product updateProduct(Long id, Product product) {

        Optional<Product> existingProductOptional =
                productRepository.findById(id);

        if (existingProductOptional.isPresent()) {

            Product existingProduct =
                    existingProductOptional.get();

            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setQuantity(product.getQuantity());

            if (product.getCategory() != null &&
                    product.getCategory().getId() != null) {

                Category category = categoryRepository
                        .findById(product.getCategory().getId())
                        .orElseThrow(() ->
                                new RuntimeException("Category not found"));

                existingProduct.setCategory(category);
            }

            return productRepository.save(existingProduct);
        }

        return null;
    }

    // Delete product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
