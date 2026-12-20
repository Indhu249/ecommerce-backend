package com.example.TrailProject.Controller;

import com.example.TrailProject.Entity.Product;
import com.example.TrailProject.Service.ProductService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@SecurityRequirement(name = "basicAuth")
@Tag(name = "Products", description = "Product catalog and inventory operations")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Homepage with Swagger documentation link
    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Product Catalog API</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background-color: #f4f6f9;
                            text-align: center;
                            padding: 80px 20px;
                        }

                        .container {
                            background: white;
                            padding: 40px;
                            border-radius: 12px;
                            max-width: 600px;
                            margin: auto;
                            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
                        }

                        h1 {
                            color: #263238;
                        }

                        p {
                            color: #607d8b;
                            font-size: 16px;
                        }

                        .swagger-btn {
                            display: inline-block;
                            margin-top: 25px;
                            padding: 14px 25px;
                            background-color: #49a078;
                            color: white;
                            text-decoration: none;
                            border-radius: 6px;
                            font-weight: bold;
                        }

                        .swagger-btn:hover {
                            background-color: #367c5a;
                        }
                    </style>
                </head>

                <body>
                    <div class="container">
                        <h1>Welcome to Product Catalog API</h1>

                        <p>Spring Boot E-commerce Backend</p>

                        <p>
                            Your application is running successfully!
                        </p>

                        <a class="swagger-btn"
                           href="/swagger-ui/index.html">
                            Explore API Documentation
                        </a>
                    </div>
                </body>
                </html>
                """;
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
