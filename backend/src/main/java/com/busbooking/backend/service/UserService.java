package com.busbooking.backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.backend.model.User;
import com.busbooking.backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User login(String username, String password) {

        Optional<User> userOpt = repo.findByUsername(username);

        if (userOpt.isEmpty()) {
            return null;
        }

        User user = userOpt.get();

        if (user.getPassword().trim().equals(password.trim())) {
            return user;
        }

        return null;
    }

    public User register(User user) {
        return repo.save(user);
    }
}