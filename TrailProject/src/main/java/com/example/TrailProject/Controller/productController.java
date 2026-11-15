package com.example.TrailProject.Controller;

import com.example.TrailProject.Entity.Product;
import com.example.TrailProject.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class productController {
     @Autowired
     private ProductService productService;
    @GetMapping("/fetch")
    public String get(){
        return "Hello from Springboot application";
    }
    @PostMapping("/addproduct")
        public Product addProduct(@RequestBody Product product){
            return productService.addProduct(product);
    }
    @GetMapping("/fetchall")
    public List<Product> getProducts(){
        return productService.getProducts();
    }
    @PutMapping("/modifyproduct/{id}")
    public Product modifyProduct(@PathVariable long id , @RequestBody Product product){
        return productService.modifyProduct(id, product);
    }
    @DeleteMapping("/deleteProduct/{id}")
    public void deleteProduct(@PathVariable long id){
        productService.deleteProduct(id);
    }
}
