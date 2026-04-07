package servlets;


import models.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import utils.DatabaseConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Show the login form
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DatabaseConnection.getConnection()) {

                String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, username);
                    pstmt.setString(2, password); // In a real app, compare hashes instead!

                    ResultSet rs = pstmt.executeQuery();

                    if (rs.next()) {
                        // Success! Create a User object from the database row
                        User loggedInUser = new User();
                        loggedInUser.setId(rs.getInt("id"));
                        loggedInUser.setUsername(rs.getString("username"));
                        loggedInUser.setEmail(rs.getString("email"));

                        // Create a session and store the user object in it
                        HttpSession session = request.getSession();
                        session.setAttribute("currentUser", loggedInUser);

                        // Redirect to the home page or search page
                        response.sendRedirect("search");
                    } else {
                        // Invalid credentials
                        response.sendRedirect("login?error=invalid_credentials");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login?error=database_error");
        }
    }
}