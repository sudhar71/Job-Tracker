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

	// REGISTER
	public ResponseEntity<ResponseStructure<User>> register(User user) {

		user.setRole("USER");

		User savedUser = userDAO.save(user);

		ResponseStructure<User> rs = new ResponseStructure<>();

		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("User Registered Successfully");
		rs.setData(savedUser);

		return new ResponseEntity<>(rs, HttpStatus.CREATED);
	}

	// LOGIN
	public ResponseEntity<ResponseStructure<User>> login(User user) {

		User existingUser = userDAO.findByEmail(user.getEmail());

		ResponseStructure<User> rs = new ResponseStructure<>();

		if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {

			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Login Successful");
			rs.setData(existingUser);

			return new ResponseEntity<>(rs, HttpStatus.OK);
		}

		rs.setStatusCode(HttpStatus.UNAUTHORIZED.value());

		rs.setMessage("Invalid Credentials");
		rs.setData(null);

		return new ResponseEntity<>(rs, HttpStatus.UNAUTHORIZED);
	}
}