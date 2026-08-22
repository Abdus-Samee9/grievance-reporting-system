<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Grievance & Complaint Redressal System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <div class="brand">GRS &mdash; Ward Grievance Register</div>
        <div>
            <a href="login.jsp">Login</a>
            <a href="register">Register</a>
        </div>
    </div>

    <div class="container">
        <div class="hero">
            <span class="eyebrow">Ward Grievance Register &middot; <span class="case-number">Case log open</span></span>
            <h1>Report the issue. Get a case number. Watch it move.</h1>
            <p class="lede">
                File a complaint about a streetlight, water line, garbage pickup, or road
                damage in your ward. Every complaint becomes a tracked case &mdash;
                Pending, In Progress, Resolved &mdash; with a full timeline of what your
                ward officer did about it.
            </p>
            <div class="actions">
                <a class="btn" href="register">Open a case</a>
                <a class="btn-ghost" href="login.jsp">I already have an account</a>
            </div>

            <div class="category-strip">
                <div>Streetlight</div>
                <div>Water Supply</div>
                <div>Garbage</div>
                <div>Road Damage</div>
            </div>
        </div>
    </div>
</body>
</html>
