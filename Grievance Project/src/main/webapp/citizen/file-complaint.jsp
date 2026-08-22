<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>File a Complaint - GRS</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
    <div class="navbar">
        <div class="brand">GRS - Citizen</div>
        <div>
            <a href="dashboard">My complaints</a>
            <a href="../logout">Logout</a>
        </div>
    </div>
    <div class="container">
        <div class="card" style="max-width:520px;margin:0 auto;">
            <h2>File a new complaint</h2>
            <form action="file-complaint" method="post">
                <div class="form-group">
                    <label>Category</label>
                    <select name="category" required>
                        <option value="Streetlight">Streetlight</option>
                        <option value="Water Supply">Water Supply</option>
                        <option value="Garbage">Garbage Collection</option>
                        <option value="Road Damage">Road Damage</option>
                        <option value="Other">Other</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Location</label>
                    <input type="text" name="location" placeholder="Street / landmark" required>
                </div>
                <div class="form-group">
                    <label>Description</label>
                    <textarea name="description" required></textarea>
                </div>
                <button type="submit">Submit complaint</button>
            </form>
        </div>
    </div>
</body>
</html>
