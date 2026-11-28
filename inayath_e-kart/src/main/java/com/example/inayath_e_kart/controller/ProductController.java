package com.example.inayath_e_kart.controller;

import com.example.inayath_e_kart.models.Products;
import com.example.inayath_e_kart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    ProductService productService;

    ProductController(ProductService productService){
        this.productService = productService;
    }

    //Basic CRUD operations

    // GET requests for fetching product data
    // with pagination, filtering and sorting
    @GetMapping
    public ResponseEntity<Page<Products>> getProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Boolean active,
            @PageableDefault(size = 12, sort = "name") Pageable pageable){
        return ResponseEntity.ok(productService.getProducts(
                search, categoryId, minPrice, maxPrice, active, pageable
        ));
    }

    // GET product by id
    @GetMapping("/{id}")
    public ResponseEntity<Products> getProductById(@PathVariable int id) {

        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    //  POST requests for product creation(saving product)
    @PostMapping("/")
    public ResponseEntity<Products> saveProduct(@RequestBody Products product){

        Products savedProduct = productService.saveProduct(product);

        return ResponseEntity.status(201).body(savedProduct);
    }

    //  PUT requests for product updation  (updating product)
    @PutMapping("/{id}")
    public ResponseEntity<Products> updateProduct(
            @PathVariable int id,
            @RequestBody Products product){

        return productService.updateProduct(id, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  DELETE requests for product deletion(updating product)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id){

        boolean deleted = productService.deleteProduct(id);

        if(deleted){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


    // Product search and category

    // GET by product category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Products>> getProductsByCategory(
            @PathVariable int categoryId) {

        return ResponseEntity.ok(
                productService.getProductsByCategory(categoryId)
        );
    }

    // UPDATE stock quantity
    @PatchMapping("/{id}/stock")
    public ResponseEntity<Products> updateStock(
            @PathVariable int id,
            @RequestBody StockUpdateRequest request){
        return productService.updateStock(id, request.quantity())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Activate product
    @PatchMapping("/{id}/activate")
    public ResponseEntity<Products> activateProduct(@PathVariable int id){
        return productService.updateProductStatus(id, true)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // Deactivate product
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Products> deactivateProduct(@PathVariable int id) {

        return productService.updateProductStatus(id, false)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Request body for stock updates
    public record StockUpdateRequest(Integer quantity){

    }

}
