package com.saikat.multipleDataSource.mongo1.service;

import com.saikat.multipleDataSource.mongo1.document.User;
import com.saikat.multipleDataSource.mongo1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private UserRepository repository;

    public List<User> getAll() {
        return repository.findAll();
    }

    public User save(User user) {
        return repository.save(user);
    }

    public User update(String id, User user) {

        User u = repository.findById(id).orElseThrow();

        u.setName(user.getName());
        u.setEmail(user.getEmail());

        return repository.save(u);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
