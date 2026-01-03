
package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add product
    public String addProduct(String name) {
        Optional<Product> existingProduct =
                productRepository.findByNameIgnoreCase(name);
        if (existingProduct.isPresent()) {
            return "Product with this name already exists";
        }
        Product product = new Product();
        product.setName(name);
        product.setStock(0);
        productRepository.save(product);
        return "Product added successfully";
    }

    // Edit product
    public String editProduct(Long productId, String name, Long categoryId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if(productOpt.isEmpty()) return "Product not found";

        Optional<Product> existingProduct =
                productRepository.findByNameIgnoreCase(name);
        if (existingProduct.isPresent()) {
            return "Product with this name already exists";
        }
        Product product = productOpt.get();
        product.setName(name);

        productRepository.save(product);
        return "Product updated successfully";
    }

    // Delete product
    public String deleteProduct(Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if(productOpt.isEmpty()) return "Product not found";

        productRepository.delete(productOpt.get());
        return "Product deleted successfully";
    }

    // List all products
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    // Search by name
    public List<Product> searchByName(String name) {

        return productRepository.findByNameContainingIgnoreCase(name);
    }

}
