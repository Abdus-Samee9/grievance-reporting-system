<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.grs.model.Complaint" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Complaints - GRS</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
    <div class="navbar">
        <div class="brand">GRS - Citizen</div>
        <div>
            <a href="file-complaint">File new complaint</a>
            <a href="../logout">Logout</a>
        </div>
    </div>
    <div class="container">
        <h2 style="margin-bottom:16px;">My complaints</h2>

        <% if (request.getParameter("filed") != null) { %>
            <p class="success">Complaint submitted successfully.</p>
        <% } %>

        <div class="card">
            <%
                List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaints");
            %>
            <% if (complaints == null || complaints.isEmpty()) { %>
                <p>You haven't filed any complaints yet.</p>
            <% } else { %>
                <table>
                    <tr>
                        <th>Category</th>
                        <th>Location</th>
                        <th>Status</th>
                        <th>Filed on</th>
                        <th></th>
                    </tr>
                    <% for (Complaint c : complaints) { %>
                        <tr>
                            <td><%= c.getCategory() %></td>
                            <td><%= c.getLocation() %></td>
                            <td><span class="badge badge-<%= c.getStatus() %>"><%= c.getStatus() %></span></td>
                            <td><%= c.getCreatedAt() %></td>
                            <td><a class="link-inline" href="../complaint-detail?id=<%= c.getId() %>">View</a></td>
                        </tr>
                    <% } %>
                </table>
            <% } %>
        </div>
    </div>
</body>
</html>
