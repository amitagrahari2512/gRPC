package com.example.grpc.repository;


import com.example.grpc.model.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class UserRepository {

    private final Map<Long, User> users = new HashMap<>();

    public UserRepository() {
        users.put(1L, new User(1L, "Amit", "amit@example.com", "9876543210"));
        users.put(2L, new User(2L, "Rahul", "rahul@example.com", "9123456780"));
        users.put(3L, new User(3L, "Neha", "neha@example.com", "9988776655"));
    }

    public User findById(Long id) {
        return users.get(id);
    }

    public List<User> findAll() {
        return users.values().stream().toList();
    }
}