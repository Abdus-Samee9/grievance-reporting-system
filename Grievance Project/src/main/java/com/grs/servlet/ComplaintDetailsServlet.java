package com.grs.servlet;

import java.io.IOException;
import java.util.List;

import com.grs.dao.ComplaintDAO;
import com.grs.daoimpl.ComplaintDAOImpl;
import com.grs.model.Complaint;
import com.grs.model.ComplaintUpdate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/complaint-detail")
public class ComplaintDetailsServlet extends HttpServlet{

	private final ComplaintDAO cdao = new ComplaintDAOImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	HttpSession session = req.getSession(false);
	
	if(session == null || session.getAttribute("userRole") == null)
	{
		resp.sendRedirect("login.jsp");
		return;
	}
	
	int complaintId = Integer.parseInt(req.getParameter("id"));
	
	Complaint complaint = cdao.findById(complaintId);
	List<ComplaintUpdate> updates = cdao.findUpdatesByComplaintId(complaintId);
	
	req.setAttribute("complaint", complaint);
	req.setAttribute("updates", updates);
	
	req.getRequestDispatcher("/complaint-detail.jsp").forward(req, resp);
	
	}
	
	
}
