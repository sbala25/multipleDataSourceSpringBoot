package com.saikat.multipleDataSource.mysql.service;


import com.saikat.multipleDataSource.mysql.entity.Student;
import com.saikat.multipleDataSource.mysql.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(transactionManager = "mysqlTransactionManager")
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public Student update(Integer id, Student student) {

        Student s = repository.findById(id).orElseThrow();

        s.setName(student.getName());
        s.setEmail(student.getEmail());

        return repository.save(s);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public Student getById(Integer id) {
        return repository.findById(id).orElseThrow();
    }
}
