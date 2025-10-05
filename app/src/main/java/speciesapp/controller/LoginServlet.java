package speciesapp.controller;

import speciesapp.utils.DBConnection;
import speciesapp.utils.PasswordUtil;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// this servlet handles login stuff when user hits /login
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // triggered when someone submits login form with POST
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // get values from the login form
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // hash the password so it matches the hash in db
        String hashed = PasswordUtil.hashPassword(password);

        System.out.println("🔧 Received username: " + username);
        System.out.println("🔧 Hashed password: " + hashed);

        // this query checks if the username + hash combo exist
        String sql = "SELECT * FROM all_login WHERE username=? AND password_hash=?";

        // try to connect to db and run the query
        try (Connection conn = DBConnection.getConnection(); // uses mariadb conn util
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // put the form values into the prepared stmt
            stmt.setString(1, username);
            stmt.setString(2, hashed);

            // run the query
            ResultSet rs = stmt.executeQuery();

            // get root path so we can redirect properly
            String contextPath = request.getContextPath();

            if (rs.next()) {
                // if we found a row match, login is valid
                System.out.println("success");

                // make a session and store username in it
                HttpSession session = request.getSession();
                session.setAttribute("username", username);

                // redirect to welcome page
                response.sendRedirect(contextPath + "welcome.jsp");
            } else {
                // no match = bad login
                System.out.println("fail");

                // send them to error page
                response.sendRedirect(contextPath + "error.jsp");
            }

        } catch (SQLException e) {
            // db blew up so we throw servlet excep
            throw new ServletException(e);
        }
    }
}


