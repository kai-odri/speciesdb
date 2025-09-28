<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body>

<div class="register-container">
    <h2>Login</h2>

    <form method="post" action="register">
      Username: <input type="text" name="username" required><br/>
      Email: <input type="text" name="email" required><br/>
      Password: <input type="password" name="password" required>
      <button type="button" id="togglePassword" style="position: absolute; right: 5px; top: 50%; transform: translateY(-50%);">
        Show
      </button><br/>
      <input type="submit" value="Register New Account">
    </form>

    <div class="footer">
        2025 Wiki Admin Console
    </div>
</div>
    <%= "Context path: " + request.getContextPath() %>
</body>
</html>

