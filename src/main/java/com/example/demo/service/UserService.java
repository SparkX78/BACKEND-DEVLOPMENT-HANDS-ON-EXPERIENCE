package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User createUser(User user) {
        return repo.save(user);
    }

    public User getUser(int id) {
        return repo.findById(id);
    }

    public String deleteUser(int id) {
        repo.delete(id);
        return "User deleted";
    }
}