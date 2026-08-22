package com.grs.dao;

import java.util.List;

import com.grs.daoimpl.ComplaintDAOImpl;
import com.grs.model.Complaint;

public class TestComplaintDAO {

	public static void main(String[] args) {

		ComplaintDAOImpl dao = new ComplaintDAOImpl();

		/*
		 * Complaint c = new Complaint();
		 * 
		 * c.setUserId(2); c.setCategory("Power Cut Problems");
		 * c.setDescription("When the rainig started intantly cut the power");
		 * c.setLocation("Surjapur dist- Supaul"); c.setWard("Ward-2");
		 * 
		 * boolean saved = dao.fileComplaint(c); if(saved) {
		 * System.out.println("Complaint Filled Successfully...");
		 * 
		 * } else { System.err.println("Complaint Filing Failed"); }
		 */

		List<Complaint> myCom = dao.findByUserId(2);

		System.out.println("\nComplaint Of User 1");

		if (!myCom.isEmpty()) {

			int complaintId = myCom.get(0).getId(); // latest complaint

			Complaint single = dao.findById(complaintId);

			if (single != null) {
				System.out.println("Complaint Found: " + single.getDescription());
			}

			boolean updated = dao.updateStatus(complaintId, "IN_PROGRESS", "Team assigned", "Mr. Wick");

			System.out.println(updated ? "Status Updated Successfully" : "Status Update Failed");
		}
	}

}
