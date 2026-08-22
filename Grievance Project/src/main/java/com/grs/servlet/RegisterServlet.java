package com.grs.servlet;

import java.io.IOException;

import com.grs.dao.UserDAO;
import com.grs.daoimpl.UserDAOImpl;
import com.grs.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	private final UserDAO dao = new UserDAOImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		req.getRequestDispatcher("register.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String role = req.getParameter("role");
		String ward = req.getParameter("ward");

		if (name == null || email == null || password == null || ward == null || name.trim().isEmpty()
				|| email.trim().isEmpty() || password.trim().isEmpty()) {

			req.setAttribute("error", "All fields are required!");
			req.getRequestDispatcher("register.jsp").forward(req, resp);
			return;
		}
		
		User u = new User();
		u.setName(name);
		u.setEmail(email);
		u.setPassword(password);
		u.setRole(role);
		u.setWard(ward);
		
		boolean success = dao.register(u);
		
		if(success)
		{
			resp.sendRedirect("login.jsp?registered=true");
		}else {
			req.setAttribute("error", "Email Already Registered. Trying To Logging.");
			req.getRequestDispatcher("register.jsp").forward(req, resp);
		}
	}
}
