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

// SO THIS IS JUST MOSTLY THE SAME AS LOGINSERVLET BECAUSE ITS NOT DONE YET
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");// retrieve form values from when login button is pressed
        String hashed = PasswordUtil.hashPassword(password);
        System.out.println("🔧 Received username: " + username);
        System.out.println("🔧 Hashed password: " + hashed);

        String sql = "SELECT * FROM all_login WHERE username=? AND password_hash=?";

        try (Connection conn = DBConnection.getConnection(); //connect to mariadb on default port
             PreparedStatement stmt = conn.prepareStatement(sql)) { //create prepared statement to sanitize inputs

            stmt.setString(1, username);
            stmt.setString(2, hashed); // add to prepared statement
            ResultSet rs = stmt.executeQuery();

            String contextPath = request.getContextPath();
            if (rs.next()) {
                System.out.println("success");
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                response.sendRedirect(contextPath + "welcome.jsp"); //
            } else {
                System.out.println("fail");
                response.sendRedirect(contextPath + "error.jsp");
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

