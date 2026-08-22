package com.grs.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.grs.dao.UserDAO;
import com.grs.model.User;
import com.grs.utils.DBConnectionUtils;
import com.grs.utils.PasswordUtils;

public class UserDAOImpl implements UserDAO {

	public boolean register(User user) {

		boolean k = false;
		String sqlQuery = "insert into users (name, email, password, role, ward) VALUES (?,?,?,?,?)";
		try (Connection con = DBConnectionUtils.getConnection();
				PreparedStatement ps = con.prepareStatement(sqlQuery)) {
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, PasswordUtils.hash(user.getPassword()));
			ps.setString(4, user.getRole());
			ps.setString(5, user.getWard());
			k = ps.executeUpdate() == 1;
		} catch (SQLIntegrityConstraintViolationException duplicate) {
			return false;
		} catch (SQLException e) {
			throw new RuntimeException("Registering Failed.. ", e);
		}
		return k;
	}

	public User findByEmail(String email) {
		String sql = "select * from users where email = ?";

		try (Connection con = DBConnectionUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, email);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				User u = new User();
				u.setId(rs.getInt("id"));
				u.setName(rs.getString("name"));
				u.setEmail(rs.getString("email"));
				u.setPassword(rs.getString("password"));
				u.setRole(rs.getString("role"));
				u.setWard(rs.getString("ward"));

				return u;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public User login(String email, String password) {

		User user = findByEmail(email);

		if (user != null && PasswordUtils.matches(password, user.getPassword())) {
			return user;
		}

		return null;
	}
}
