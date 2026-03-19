package com.example.productsearchapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import com.example.productsearchapp.entity.Product;
import com.example.productsearchapp.repository.ProductRepository;

@SpringBootApplication
public class ProductsearchappApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductsearchappApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop", "Electronics", 70000));
            repo.save(new Product("Smartphone", "Electronics", 30000));
        };
    }
}