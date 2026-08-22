package com.grs.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class ComplaintUpdate {

	private int id;
	private int complaintId;
	private String remark;
	private String updatedBy;
	private String statusUpdate;
	private Timestamp updatedAt;

	public ComplaintUpdate() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getComplaintId() {
		return complaintId;
	}

	public void setComplaintId(int complaintId) {
		this.complaintId = complaintId;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getStatusUpdate() {
		return statusUpdate;
	}

	public void setStatusUpdate(String statusUpdate) {
		this.statusUpdate = statusUpdate;
	}

	public Timestamp getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Timestamp createdAt) {
		this.updatedAt = createdAt;
	}

}
