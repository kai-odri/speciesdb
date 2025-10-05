<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>

<head>
    <title>Login</title>
    <!-- linkin to the css file for styling -->
    <link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body>

<!-- main box where login form goes -->
<div class="login-container">
    <h2>Login</h2>

    <!-- login form sends POST request to /login servlet -->
    <form method="post" action="login">

      <!-- username input -->
      <input type="text" name="username" placeholder="Username" required><br/>

      <!-- password field + show/hide toggle -->
      <div style="position: relative;">
          <input type="password" id="loginPassword" name="password" placeholder="Password" required>

          <!-- inject a little show/hide eye button using JSP include -->
          <jsp:include page="/WEB-INF/includes/passwordToggle.jspf">
              <jsp:param name="inputId" value="loginPassword" />
          </jsp:include>
      </div>

      <input type="submit" value="Login">
    </form>

    <div class="footer">
        2025 Species Wiki
    </div>
</div>


<!-- loading the js for password visibility toggle -->
<script src="js/passwordtoggle.js"></script>
</body>
</html>

