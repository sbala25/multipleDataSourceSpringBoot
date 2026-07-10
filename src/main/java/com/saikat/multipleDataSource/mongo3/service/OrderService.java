package com.saikat.multipleDataSource.mongo3.service;

import com.saikat.multipleDataSource.mongo3.entity.Order;
import com.saikat.multipleDataSource.mongo3.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order save(Order order) {
        return repository.save(order);
    }

    public Order update(String id, Order order) {

        Order existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        existing.setCustomerName(order.getCustomerName());
        existing.setTotalAmount(order.getTotalAmount());

        return repository.save(existing);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
