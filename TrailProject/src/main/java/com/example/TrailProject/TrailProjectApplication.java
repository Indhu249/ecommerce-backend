package com.example.TrailProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
@OpenAPIDefinition(info = @Info(title = "Product Catalog API", version = "1.0.0", description = "Manage products and inventory quantities."))
public class TrailProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(TrailProjectApplication.class, args);
    }
}
