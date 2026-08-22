package com.grs.dao;


import java.util.List;

import com.grs.model.Complaint;
import com.grs.model.ComplaintUpdate;

public interface ComplaintDAO {

	boolean fileComplaint(Complaint complaint);

	List<Complaint> findByUserId(int uId);

	List<Complaint> findByWard(String ward, String statusFilter, String categoryFilter);

	Complaint findById(int complaintId);

	boolean updateStatus(int complaintId, String newStatus, String remark, String updatedBy);

	List<ComplaintUpdate> findUpdatesByComplaintId(int complaintId);

}
