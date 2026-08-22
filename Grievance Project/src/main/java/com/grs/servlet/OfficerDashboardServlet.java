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
@WebServlet("/officer/dashboard")
public class OfficerDashboardServlet extends HttpServlet{
	
	private final ComplaintDAO cdao = new  ComplaintDAOImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		HttpSession session = req.getSession(false);

		if (session == null || !"OFFICER".equals(session.getAttribute("userRole"))) {
		    resp.sendRedirect("../login.jsp");
		    return;
		}
		
		String ward = (String) session.getAttribute("userWard");
		String statusFilter = req.getParameter("status");
		String categoryFilter = req.getParameter("category");
		
		List<Complaint> complaints = cdao.findByWard(ward, statusFilter, categoryFilter);
		
		req.setAttribute("complaints", complaints);
		req.setAttribute("statusFilter", statusFilter);
		req.setAttribute("categoryFilter", categoryFilter);
		
		req.getRequestDispatcher("/officer/dashboard.jsp").forward(req, resp);
	}

}
