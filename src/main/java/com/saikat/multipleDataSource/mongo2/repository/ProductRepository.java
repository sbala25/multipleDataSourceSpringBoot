package com.saikat.multipleDataSource.mongo2.repository;

import com.saikat.multipleDataSource.mongo2.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
