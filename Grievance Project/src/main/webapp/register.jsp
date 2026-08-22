<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - GRS</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <div class="brand">GRS</div>
        <div><a href="login.jsp">Login</a></div>
    </div>
    <div class="container">
        <div class="card" style="max-width:420px;margin:0 auto;">
            <h2>Create account</h2>
            <% if (request.getAttribute("error") != null) { %>
                <p class="error"><%= request.getAttribute("error") %></p>
            <% } %>
            <form action="register" method="post">
                <div class="form-group">
                    <label>Full name</label>
                    <input type="text" name="name" required>
                </div>
                <div class="form-group">
                    <label>Email</label>
                    <input type="email" name="email" required>
                </div>
                <div class="form-group">
                    <label>Password</label>
                    <input type="password" name="password" required>
                </div>
                <div class="form-group">
                    <label>Role</label>
                    <select name="role">
                        <option value="CITIZEN">Citizen</option>
                        <option value="OFFICER">Ward Officer</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Ward</label>
                    <input type="text" name="ward" placeholder="e.g. Ward-1" required>
                </div>
                <button type="submit">Register</button>
            </form>
        </div>
    </div>
</body>
</html>
