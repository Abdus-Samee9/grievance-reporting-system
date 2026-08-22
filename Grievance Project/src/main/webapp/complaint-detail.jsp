<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.grs.model.Complaint" %>
<%@ page import="com.grs.model.ComplaintUpdate" %>
<!DOCTYPE html>
<html>
<head>
    <title>Complaint Detail - GRS</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    Complaint complaint = (Complaint) request.getAttribute("complaint");
    List<ComplaintUpdate> updates = (List<ComplaintUpdate>) request.getAttribute("updates");
    String role = (String) session.getAttribute("userRole");
    String backLink = "OFFICER".equals(role) ? "officer/dashboard" : "citizen/dashboard";
%>
    <div class="navbar">
        <div class="brand">GRS</div>
        <div>
            <a href="<%= backLink %>">Back to dashboard</a>
            <a href="logout">Logout</a>
        </div>
    </div>
    <div class="container">
        <% if (complaint == null) { %>
            <p class="error">Complaint not found.</p>
        <% } else { %>
            <div class="card">
                <h2><%= complaint.getCategory() %> — <%= complaint.getLocation() %></h2>
                <p style="margin:10px 0;"><%= complaint.getDescription() %></p>
                <p>Status: <span class="badge badge-<%= complaint.getStatus() %>"><%= complaint.getStatus() %></span></p>
                <p style="margin-top:6px;font-size:13px;color:#666;">
                    Filed by <%= complaint.getCitizenName() %> on <%= complaint.getCreatedAt() %>
                </p>
            </div>

            <div class="card">
                <h3>Status timeline</h3>
                <div class="timeline">
                    <% if (updates == null || updates.isEmpty()) { %>
                        <p>No updates yet.</p>
                    <% } else { %>
                        <% for (ComplaintUpdate u : updates) { %>
                            <div class="timeline-item">
                                <div><strong><%= u.getUpdatedAt() %></strong> — <%= u.getRemark() %></div>
                                <div class="meta">by <%= u.getUpdatedBy() %> on <%= u.getUpdatedAt() %></div>
                            </div>
                        <% } %>
                    <% } %>
                </div>
            </div>

            <% if ("OFFICER".equals(role)) { %>
                <div class="card">
                    <h3>Update status</h3>
                    <form action="officer/update-status" method="post">
                        <input type="hidden" name="complaintId" value="<%= complaint.getId() %>">
                        <div class="form-group">
                            <label>New status</label>
                            <select name="status" required>
                                <option value="PENDING">Pending</option>
                                <option value="IN_PROGRESS">In Progress</option>
                                <option value="RESOLVED">Resolved</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label>Remark</label>
                            <textarea name="remark" placeholder="e.g. Team dispatched, expected fix in 2 days" required></textarea>
                        </div>
                        <button type="submit">Save update</button>
                    </form>
                </div>
            <% } %>
        <% } %>
    </div>
</body>
</html>
