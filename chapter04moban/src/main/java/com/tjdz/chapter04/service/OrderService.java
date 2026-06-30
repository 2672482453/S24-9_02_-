package com.tjdz.chapter04.service;

import com.tjdz.chapter04.entity.Order;

import java.math.BigDecimal;
import java.util.List;

public interface OrderService {
    List<Order> listAll();
    Order getById(Integer id);
    void add(Order order);
    void update(Order order);
    void delete(Integer id);
    List<Order> search(String keyword);
    long countByStatus(String status);
    BigDecimal sumActiveRent();
}
