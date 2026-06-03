package com.example.ex1ss18.repository;
import com.example.ex1ss18.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}


