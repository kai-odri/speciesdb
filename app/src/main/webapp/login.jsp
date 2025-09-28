<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>


<head>
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body>

<div class="login-container">
    <h2>Login</h2>

    <form method="post" action="login">
      Username: <input type="text" name="username" placeholder="Password" required><br/>
<div style="position: relative;">
    <input type="password" id="loginPassword" name="password" placeholder="Password" required>
    <jsp:include page="/WEB-INF/includes/passwordToggle.jspf">
        <jsp:param name="inputId" value="loginPassword" />
    </jsp:include>
</div>
      <input type="submit" value="Login">
    </form>

    <div class="footer">
        2025 Wiki Admin Console
    </div>
</div>
    <%= "Context path: " + request.getContextPath() %>
  
<script src="js/passwordtoggle.js"></script>
</body>
</html>

