package com.example.inayath_e_kart.service;

import com.example.inayath_e_kart.models.Products;
import com.example.inayath_e_kart.models.Category;
import com.example.inayath_e_kart.repositories.ProductsRepository;
import com.example.inayath_e_kart.repositories.CategoryRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductsRepository productsRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(
            ProductsRepository productsRepository,
            CategoryRepository categoryRepository) {

        this.productsRepository = productsRepository;
        this.categoryRepository = categoryRepository;
    }


    // ==========================================
    // 1. PRODUCT CRUD OPERATIONS
    // ==========================================

    // Get products with filtering, searching and pagination
    public Page<Products> getProducts(
            String search,
            Integer categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Boolean active,
            Pageable pageable) {

        Specification<Products> spec = (root, query, cb) -> {

            var predicates = new java.util.ArrayList<jakarta.persistence.criteria.Predicate>();

            if (search != null && !search.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                "%" + search.toLowerCase() + "%"
                        )
                );
            }

            if (categoryId != null) {
                predicates.add(
                        cb.equal(root.get("category").get("id"), categoryId)
                );
            }

            if (minPrice != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(root.get("price"), minPrice)
                );
            }

            if (maxPrice != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(root.get("price"), maxPrice)
                );
            }

            if (active != null) {
                predicates.add(
                        cb.equal(root.get("active"), active)
                );
            }

            return cb.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };

        return productsRepository.findAll(spec, pageable);
    }


    // Get product by ID
    public Optional<Products> getProductById(int id) {
        return productsRepository.findById(id);
    }


    // Add new product
    public Products saveProduct(Products product) {

        if (product.getCategory() == null) {
            throw new IllegalArgumentException("Category is required");
        }

        Category category = categoryRepository.findById(
                product.getCategory().getId()
        ).orElseThrow(() -> new IllegalArgumentException("Category not found"));

        product.setCategory(category);

        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        return productsRepository.save(product);
    }


    // Update entire product
    public Optional<Products> updateProduct(int id, Products updatedProduct) {

        return productsRepository.findById(id).map(existingProduct -> {

            existingProduct.setName(updatedProduct.getName());
            existingProduct.setDescription(updatedProduct.getDescription());
            existingProduct.setSKU(updatedProduct.getSKU());
            existingProduct.setPrice(updatedProduct.getPrice());
            existingProduct.setStockQuantity(updatedProduct.getStockQuantity());

            if (updatedProduct.getCategory() != null) {

                Category category = categoryRepository.findById(
                        updatedProduct.getCategory().getId()
                ).orElseThrow(() -> new IllegalArgumentException("Category not found"));

                existingProduct.setCategory(category);
            }

            existingProduct.setUpdatedAt(LocalDateTime.now());

            return productsRepository.save(existingProduct);
        });
    }


    // Delete product
    public boolean deleteProduct(int id) {

        if (!productsRepository.existsById(id)) {
            return false;
        }

        productsRepository.deleteById(id);
        return true;
    }


    // ==========================================
    // 2. CATEGORY OPERATIONS
    // ==========================================

    // Get products by category
    public List<Products> getProductsByCategory(int categoryId) {

        return productsRepository.findByCategory_Id(categoryId);
    }


    // ==========================================
    // 3. INVENTORY MANAGEMENT
    // ==========================================

    // Get low stock products
    public List<Products> getLowStockProducts(int threshold) {

        return productsRepository.findByStockQuantityLessThanEqual(threshold);
    }


    // Update stock quantity
    public Optional<Products> updateStock(int id, Integer quantity) {

        if (quantity == null || quantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }

        return productsRepository.findById(id).map(product -> {

            product.setStockQuantity(quantity);
            product.setUpdatedAt(LocalDateTime.now());

            return productsRepository.save(product);
        });
    }


    // ==========================================
    // 4. PRODUCT STATUS MANAGEMENT
    // ==========================================

    // Activate / Deactivate product
    public Optional<Products> updateProductStatus(int id, boolean active) {

        return productsRepository.findById(id).map(product -> {

            product.setActive(active);
            product.setUpdatedAt(LocalDateTime.now());

            return productsRepository.save(product);
        });
    }
}