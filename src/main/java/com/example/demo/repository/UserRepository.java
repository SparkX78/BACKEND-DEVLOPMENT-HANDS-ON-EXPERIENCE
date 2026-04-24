package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepository {

    private Map<Integer, User> database = new HashMap<>();

    public User save(User user) {
        database.put(user.getId(), user);
        return user;
    }

    public User findById(int id) {
        return database.get(id);
    }

    public void delete(int id) {
        database.remove(id);
    }
}