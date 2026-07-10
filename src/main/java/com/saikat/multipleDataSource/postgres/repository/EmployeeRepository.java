package com.saikat.multipleDataSource.postgres.repository;

import com.saikat.multipleDataSource.postgres.entrity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
