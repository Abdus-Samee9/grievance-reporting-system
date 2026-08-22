package com.grs.servlet;

import java.io.IOException;

import com.grs.dao.ComplaintDAO;
import com.grs.daoimpl.ComplaintDAOImpl;
import com.grs.model.Complaint;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/citizen/file-complaint")
public class FileComplaintServlet extends HttpServlet {

	private final ComplaintDAO cdao = new ComplaintDAOImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		if (!isLoggedInCitizen(req)) {
			resp.sendRedirect("../login.jsp");
			return;
		}
		req.getRequestDispatcher("/citizen/file-complaint.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		if (!isLoggedInCitizen(req)) {
			resp.sendRedirect("../login.jsp");
			return;
		}
		HttpSession session = req.getSession();
		int userId = (int) session.getAttribute("userId");
		String ward = (String) req.getAttribute("userWard");
		
		
		Complaint c = new Complaint();
		
		c.setUserId(userId);
		c.setCategory(req.getParameter("category"));
		c.setDescription(req.getParameter("description"));
		c.setLocation(req.getParameter("location"));
		c.setWard(ward);
		
		cdao.fileComplaint(c);
		
		resp.sendRedirect("dashboard?filed=true");

	}

	private boolean isLoggedInCitizen(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		return session != null && "CITIZEN".equals(session.getAttribute("userRole"));
	}
}
