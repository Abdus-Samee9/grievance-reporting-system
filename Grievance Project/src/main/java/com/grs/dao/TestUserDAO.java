package com.grs.dao;

import com.grs.daoimpl.UserDAOImpl;
import com.grs.model.User;

public class TestUserDAO {

	public static void main(String[] args) {

		UserDAOImpl dao = new UserDAOImpl();

		User u = dao.login("samee@gmail.com", "abdus123");

		if (u != null) {
			System.out.println("Welcome! " + u.getName() + " And Your " + u.getWard());
		} else {
			System.out.println("Invalid Email or Password");
		}

	}
}
