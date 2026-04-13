package servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import utils.DatabaseConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // If they just visit /register, show them the registration form
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DatabaseConnection.getConnection()) {
                try (Statement stmt = conn.createStatement()) {

                    String sql = "INSERT INTO users (username, email, password) VALUES ('"
                            + username + "', '"
                            + email + "', '"
                            + password + "')";

                    int rowAffected = stmt.executeUpdate(sql);
                    if (rowAffected > 0) {
                        response.sendRedirect("login");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}