package com.ty.lms.controller;

import com.ty.lms.dao.UserDAO;
import com.ty.lms.model.User;

public class AuthController {

	UserDAO dao = new UserDAO();

	public void register(User u) {
		boolean status = dao.register(u);

		if(status)
		System.out.println("Registration successful");
		else
		System.out.println("Registration failed");
	}

	public User login(String email,String password) {
		return dao.login(email,password);
	}

}