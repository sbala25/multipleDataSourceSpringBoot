package com.saikat.multipleDataSource.mongo3.repository;

import com.saikat.multipleDataSource.mongo3.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, String> {
}
