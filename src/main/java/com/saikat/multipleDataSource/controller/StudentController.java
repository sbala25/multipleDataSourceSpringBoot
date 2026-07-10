package com.saikat.multipleDataSource.controller;

import com.saikat.multipleDataSource.mysql.entity.Student;
import com.saikat.multipleDataSource.mysql.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    public Student save(@RequestBody Student student) {
        return service.save(student);
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Integer id,
                          @RequestBody Student student) {

        return service.update(id, student);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
