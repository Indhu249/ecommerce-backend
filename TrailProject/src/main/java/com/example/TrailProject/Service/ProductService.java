package com.example.TrailProject.Service;

import com.example.TrailProject.Entity.Product;
import com.example.TrailProject.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;


    public Product addProduct(Product product) {
        return productRepository.save(product);
    }
    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public Product modifyProduct(long id, Product product) {
        Product existingProduct =
                productRepository.findById(id).get();

        existingProduct.setName(product.getName());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setPrice(product.getPrice());
        return productRepository.save(existingProduct);
    }

    public void deleteProduct(long id) {
        productRepository.deleteById(id);
    }
}
