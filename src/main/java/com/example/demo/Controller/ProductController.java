
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(1, "Laptop", "Electronics", 55000));
        products.add(new Product(2, "Mobile", "Electronics", 20000));
        products.add(new Product(3, "Chair", "Furniture", 2500));
    }

    // Display all products
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    // Search product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Add new product
    @PostMapping
    public String addProduct(@RequestBody Product product) {
        products.add(product);
        return "Product added successfully";
    }

    // Update product
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product newProduct) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(newProduct.getName());
                p.setCategory(newProduct.getCategory());
                p.setPrice(newProduct.getPrice());
                return "Product updated successfully";
            }
        }
        return "Product not found";
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        products.removeIf(p -> p.getId() == id);
        return "Product deleted successfully";
    }
}
