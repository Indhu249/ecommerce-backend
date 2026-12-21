package com.example.TrailProject.Controller;

import com.example.TrailProject.Entity.Product;
import com.example.TrailProject.Service.ProductService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.net.URI;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@Tag(name = "Products", description = "Product catalog and inventory operations")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public ResponseEntity<Void> home() {
        return ResponseEntity.status(HttpStatus.FOUND)
            .location(URI.create("/swagger-ui/index.html")).build();
    }

    // Welcome endpoint
    @GetMapping("/fetch")
    public String welcome() { return "Hello from Springboot application"; }

    @PostMapping({"/api/products", "/addproduct"})
    @ResponseStatus(HttpStatus.CREATED)
    public Product add(@Valid @RequestBody ProductRequest request) {
        return service.addProduct(request);
    }

    @GetMapping({"/api/products", "/fetchall"})
    public List<Product> list() { return service.getProducts(); }

    @GetMapping("/api/products/{id}")
    public Product get(@PathVariable long id) { return service.getProduct(id); }

    @PutMapping({"/api/products/{id}", "/modifyproduct/{id}"})
    public Product update(@PathVariable long id, @Valid @RequestBody ProductRequest request) {
        return service.modifyProduct(id, request);
    }

    @DeleteMapping({"/api/products/{id}", "/deleteProduct/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) { service.deleteProduct(id); }
}
