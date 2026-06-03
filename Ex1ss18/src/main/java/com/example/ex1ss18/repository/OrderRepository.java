package com.example.ex1ss18.repository;

import com.example.ex1ss18.entity.Order;
import com.example.ex1ss18.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}


