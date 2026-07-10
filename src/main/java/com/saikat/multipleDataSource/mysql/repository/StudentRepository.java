package com.saikat.multipleDataSource.mysql.repository;

import com.saikat.multipleDataSource.mysql.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}
