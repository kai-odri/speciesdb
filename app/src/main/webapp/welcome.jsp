<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>

    <!-- Link CSS -->
    <link rel="stylesheet" href="css/styles.css">

    <!-- Link JS -->
    <script src="js/welcome.js" defer></script>
</head>

<body>
    <h1>Welcome, <%= session.getAttribute("username") %>!</h1>
    <p>You have successfully logged in.</p>

    <div id="coolBox">This is going to pop 🔥</div>
    <p>Hello, ${sessionScope.username}</p>
    <a href="species.jsp">View All Species</a>
</body>
</html>
