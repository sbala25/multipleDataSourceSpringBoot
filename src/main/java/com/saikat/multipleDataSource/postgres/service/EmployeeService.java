package com.saikat.multipleDataSource.postgres.service;

import com.saikat.multipleDataSource.postgres.entrity.Employee;
import com.saikat.multipleDataSource.postgres.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(transactionManager = "postgresTransactionManager")
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    public Employee update(Integer id, Employee employee) {

        Employee e = repository.findById(id).orElseThrow();

        e.setName(employee.getName());
        e.setDepartment(employee.getDepartment());

        return repository.save(e);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public Employee getById(Integer id) {
        return repository.findById(id).orElseThrow();
    }
}
