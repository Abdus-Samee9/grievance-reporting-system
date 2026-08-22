package com.grs.servlet;

import java.io.IOException;

import com.grs.dao.ComplaintDAO;
import com.grs.daoimpl.ComplaintDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/officer/update-status")
public class UpdateStatusServlet extends HttpServlet {

	private final ComplaintDAO cdao = new ComplaintDAOImpl();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession(false);

		if (session == null || !"OFFICER".equals(session.getAttribute("userRole"))) {
			resp.sendRedirect("../login.jsp");
			return;
		}

		int comlaintId = Integer.parseInt(req.getParameter("complaintId"));

		String newStatus = req.getParameter("status");
		String remark = req.getParameter("remark");
		String officerName = (String) session.getAttribute("userName");

		cdao.updateStatus(comlaintId, newStatus, remark, officerName);

		resp.sendRedirect("dashboard?updated=true");

	}

}
