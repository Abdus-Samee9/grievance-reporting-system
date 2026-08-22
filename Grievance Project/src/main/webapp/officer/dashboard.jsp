<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.grs.model.Complaint" %>
<!DOCTYPE html>
<html>
<head>
    <title>Officer Dashboard - GRS</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
    <div class="navbar">
        <div class="brand">GRS - Officer</div>
        <div><a href="../logout">Logout</a></div>
    </div>
    <div class="container">
        <h2 style="margin-bottom:16px;">Complaints in your ward</h2>

        <% if (request.getParameter("updated") != null) { %>
            <p class="success">Status updated.</p>
        <% } %>

        <form class="filters" action="dashboard" method="get">
            <select name="status">
                <option value="ALL">All statuses</option>
                <option value="PENDING" <%= "PENDING".equals(request.getAttribute("statusFilter")) ? "selected" : "" %>>Pending</option>
                <option value="IN_PROGRESS" <%= "IN_PROGRESS".equals(request.getAttribute("statusFilter")) ? "selected" : "" %>>In Progress</option>
                <option value="RESOLVED" <%= "RESOLVED".equals(request.getAttribute("statusFilter")) ? "selected" : "" %>>Resolved</option>
            </select>
            <select name="category">
                <option value="ALL">All categories</option>
                <option value="Streetlight">Streetlight</option>
                <option value="Water Supply">Water Supply</option>
                <option value="Garbage">Garbage</option>
                <option value="Road Damage">Road Damage</option>
                <option value="Other">Other</option>
            </select>
            <button type="submit">Filter</button>
        </form>

        <div class="card">
            <%
                List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaints");
            %>
            <% if (complaints == null || complaints.isEmpty()) { %>
                <p>No complaints match this filter.</p>
            <% } else { %>
                <table>
                    <tr>
                        <th>Citizen</th>
                        <th>Category</th>
                        <th>Location</th>
                        <th>Status</th>
                        <th>Filed on</th>
                        <th></th>
                    </tr>
                    <% for (Complaint c : complaints) { %>
                        <tr>
                            <td><%= c.getCitizenName() %></td>
                            <td><%= c.getCategory() %></td>
                            <td><%= c.getLocation() %></td>
                            <td><span class="badge badge-<%= c.getStatus() %>"><%= c.getStatus() %></span></td>
                            <td><%= c.getCreatedAt() %></td>
                            <td><a class="link-inline" href="../complaint-detail?id=<%= c.getId() %>">View / Update</a></td>
                        </tr>
                    <% } %>
                </table>
            <% } %>
        </div>
    </div>
</body>
</html>
