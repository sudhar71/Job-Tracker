package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Dao.UserDao;
import com.example.demo.entity.User;
import com.example.demo.util.ResponseStructure;

@Service
public class UserService {

    @Autowired
    private UserDao userDAO;

    //REGISTER
    public ResponseEntity<ResponseStructure<User>> register(User user) {
        User existingUser = userDAO.findByEmail(user.getEmail());
        if (existingUser != null) {
            throw new RuntimeException("User already exists with email: " + user.getEmail());
        }
        user.setRole("USER");
        User savedUser = userDAO.save(user);
        return ResponseStructure.build(HttpStatus.CREATED, "User Registered Successfully", savedUser);
    }

    //LOGIN
    public ResponseEntity<ResponseStructure<User>> login(User user) {
        User existingUser = userDAO.findByEmail(user.getEmail());
        if (existingUser == null) {
            throw new RuntimeException("No user found with email: " + user.getEmail());
        }
        if (!existingUser.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return ResponseStructure.build(HttpStatus.OK, "Login Successful", existingUser);
    }
}