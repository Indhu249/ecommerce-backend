package com.example.TrailProject.Service;

import com.example.TrailProject.Controller.ProductRequest;
import com.example.TrailProject.Entity.Product;
import com.example.TrailProject.Repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Product addProduct(ProductRequest request) {
        return repository.save(new Product(request.name(), request.quantity(), request.price()));
    }

    @Transactional(readOnly = true)
    public List<Product> getProducts() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Product getProduct(long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @Transactional
    public Product modifyProduct(long id, ProductRequest request) {
        Product product = getProduct(id);
        product.setName(request.name());
        product.setQuantity(request.quantity());
        product.setPrice(request.price());
        return repository.save(product);
    }

    @Transactional
    public void deleteProduct(long id) { repository.delete(getProduct(id)); }
}
