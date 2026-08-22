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
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	private final UserDAO dao = new UserDAOImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		req.getRequestDispatcher("login.jsp").forward(req, resp);
		
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		User u = dao.login(email, password);
		
		if(u == null)
		{
			req.setAttribute("error", "Invalid email or password.");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
			return;
		}
		
		HttpSession session = req.getSession();
		session.setAttribute("userId", u.getId());
		session.setAttribute("userName", u.getName());
		session.setAttribute("userRole", u.getRole());
		session.setAttribute("userWard", u.getWard());
		
		if("OFFICER".equals(u.getRole()))
		{
			resp.sendRedirect("officer/dashboard");
		}else
		{
			resp.sendRedirect("citizen/dashboard");
		}
		
		
		
		
		
	}
}
