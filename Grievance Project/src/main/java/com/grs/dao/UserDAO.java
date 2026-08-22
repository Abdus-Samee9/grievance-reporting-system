package com.grs.dao;

import com.grs.model.User;

public interface UserDAO {
boolean register(User user);
User findByEmail(String email);
User login(String email, String password);

}
