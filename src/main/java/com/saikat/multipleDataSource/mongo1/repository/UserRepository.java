package com.saikat.multipleDataSource.mongo1.repository;

import com.saikat.multipleDataSource.mongo1.document.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

}
