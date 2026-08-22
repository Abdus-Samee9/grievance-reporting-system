package com.grs.servlet;

import java.io.IOException;
import java.util.List;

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
@WebServlet("/citizen/dashboard")
public class MyComplaintServlet extends HttpServlet{
	
private final ComplaintDAO cdao = new ComplaintDAOImpl();
	

@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	HttpSession session = req.getSession(false);
	
	if(session == null || !"CITIZEN".equals(session.getAttribute("userRole")))
	{
		resp.sendRedirect("../login.jsp");
		return;
	}
	
	int userId = (int) session.getAttribute("userId");
	List<Complaint> complaints = cdao.findByUserId(userId);
	
	req.setAttribute("complaints", complaints);
	req.getRequestDispatcher("/citizen/dashboard.jsp").forward(req, resp);
	
	}
	

}
