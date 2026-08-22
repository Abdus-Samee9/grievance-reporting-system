package com.grs.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.grs.dao.ComplaintDAO;
import com.grs.model.Complaint;
import com.grs.model.ComplaintUpdate;
import com.grs.utils.DBConnectionUtils;

public class ComplaintDAOImpl implements ComplaintDAO {

	@Override
	public boolean fileComplaint(Complaint complaint) {
		String sql = "INSERT INTO complaints (userId, category, description, location, ward, status) values (?, ?, ?, ?, ?, 'PENDING')";

		try (Connection con = DBConnectionUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, complaint.getUserId());
			ps.setString(2, complaint.getCategory());
			ps.setString(3, complaint.getDescription());
			ps.setString(4, complaint.getLocation());
			ps.setString(5, complaint.getWard());

			return ps.executeUpdate() == 1;

		} catch (SQLException e) {
			throw new RuntimeException("Error filing complaint", e);
		}
	}

	@Override
	public List<Complaint> findByUserId(int uId) {
		String sql = "SELECT * FROM complaints WHERE userId = ? ORDER BY created_at DESC";

		List<Complaint> list = new ArrayList<Complaint>();

		try (Connection con = DBConnectionUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, uId);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs, false));
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error fetching complaints for user", e);
		}
		return list;
	}

	@Override
	public List<Complaint> findByWard(String ward, String statusFilter, String categoryFilter) {
		StringBuilder sql = new StringBuilder("SELECT c.*, u.name AS citizen_name FROM complaints c "
				+ "JOIN users u ON c.userId = u.id WHERE c.ward = ?");

		if (statusFilter != null && !statusFilter.isEmpty() && !statusFilter.equals("ALL")) {
			sql.append(" AND c.status = ?");
		}
		if (categoryFilter != null && !categoryFilter.isEmpty() && !categoryFilter.equals("ALL")) {
			sql.append(" AND c.category = ?");
		}
		sql.append(" ORDER BY c.created_at DESC");

		List<Complaint> list = new ArrayList<>();

		try (Connection conn = DBConnectionUtils.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql.toString())) {

			int idx = 1;
			ps.setString(idx++, ward);

			if (statusFilter != null && !statusFilter.isEmpty() && !statusFilter.equals("ALL")) {

				ps.setString(idx++, statusFilter);
			}
			if (categoryFilter != null && !categoryFilter.isEmpty() && !categoryFilter.equals("ALL")) {
				ps.setString(idx++, categoryFilter);
			}
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs, true));
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error fetching complaints for ward", e);
		}
		return list;
	}

	@Override
	public Complaint findById(int complaintId) {

		String sql = "SELECT c.*, u.name AS citizen_name from complaints c "
				+ "JOIN users u ON c.userId = u.id WHERE c.id = ?";

		try (Connection con = DBConnectionUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, complaintId);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapRow(rs, true);
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error fetching complaint by id", e);
		}
		return null;
	}

	@Override
	public boolean updateStatus(int complaintId, String newStatus, String remark, String updatedBy) {
		String updateSql = "UPDATE complaints SET status = ? WHERE id = ?";
		String insertLogSql = "INSERT INTO complaint_updates (complaint_id, remark, updated_by, status_at_update) "
				+ "VALUES (?, ?, ?, ?)";

		try (Connection con = DBConnectionUtils.getConnection()) {
			con.setAutoCommit(false);

			try (PreparedStatement ps1 = con.prepareStatement(updateSql);
					PreparedStatement ps2 = con.prepareStatement(insertLogSql)) {

				ps1.setString(1, newStatus);
				ps1.setInt(2, complaintId);
				ps1.executeUpdate();

				ps2.setInt(1, complaintId);
				ps2.setString(2, remark);
				ps2.setString(3, updatedBy);
				ps2.setString(4, newStatus);
				ps2.executeUpdate();

				con.commit();
				return true;

			} catch (SQLException e) {
				con.rollback();
				throw new RuntimeException("Error updating complaint status", e);
			} finally {
				con.setAutoCommit(true);
			}
		} catch (SQLException e) {

			throw new RuntimeException("Error updating complaint status", e);
		}

	}

	@Override
	public List<ComplaintUpdate> findUpdatesByComplaintId(int complaintId) {
		String sql = "SELECT * FROM complaint_updates WHERE complaint_id = ? ORDER BY updated_at ASC";
		List<ComplaintUpdate> list = new ArrayList<>();
		try (Connection con = DBConnectionUtils.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, complaintId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					ComplaintUpdate cu = new ComplaintUpdate();
					cu.setId(rs.getInt("id"));
					cu.setComplaintId(rs.getInt("complaint_id"));
					cu.setRemark(rs.getString("remark"));
					cu.setUpdatedBy(rs.getString("updated_by"));
					cu.setStatusUpdate(rs.getString("status_at_update"));
					cu.setUpdatedAt(rs.getTimestamp("updated_at"));

					list.add(cu);

				}
			}
		} catch (Exception e) {
			throw new RuntimeException("Error fetching complaint updates", e);
		}
		return list;
	}

	private Complaint mapRow(ResultSet rs, boolean withCitizenName) throws SQLException {
		Complaint c = new Complaint();
		c.setId(rs.getInt("id"));
		c.setUserId(rs.getInt("userId"));
		c.setCategory(rs.getString("category"));
		c.setDescription(rs.getString("description"));
		c.setLocation(rs.getString("location"));
		c.setWard(rs.getString("ward"));
		c.setStatus(rs.getString("status"));
		c.setCreatedAt(rs.getTimestamp("created_at"));
		if (withCitizenName) {
			c.setCitizenName(rs.getString("citizen_Name"));
		}
		return c;
	}

}
