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
import java.sql.*;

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
                Statement stmt = conn.createStatement();
                String sql = "SELECT * FROM users WHERE username = '"
                        + username + "' AND password = '" + password + "'";
                ResultSet rs = stmt.executeQuery(sql);

                System.out.println("SQL: " + sql);

                if (rs.next()) {
                    User loggedInUser = new User();
                    loggedInUser.setId(rs.getInt("id"));
                    loggedInUser.setUsername(rs.getString("username"));
                    loggedInUser.setEmail(rs.getString("email"));

                    HttpSession session = request.getSession();
                    session.setAttribute("currentUser", loggedInUser);
                    request.getRequestDispatcher("/index.jsp").forward(request, response);
                } else {

                    response.sendRedirect("login?error=invalid_credentials");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}