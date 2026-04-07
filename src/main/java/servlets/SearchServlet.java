package servlets;

import models.Book;
import utils.DatabaseConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    // 1. ADDED: This method runs when the user simply visits the URL to see the search box
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Just send them straight to the search page
        request.getRequestDispatcher("/search.jsp").forward(request, response);
    }

    // 2. This method runs when the user clicks "Find" on the form
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        List<Book> books = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Query the database using the LIKE operator
            String sql = "SELECT * FROM books WHERE title LIKE ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, "%" + keyword + "%");

                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        books.add(new Book(
                                rs.getInt("id"),
                                rs.getString("title"),
                                rs.getString("author"),
                                rs.getDouble("price"),
                                rs.getInt("category_id")
                        ));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            // If the database fails, we can pass an error message to the JSP
            request.setAttribute("error", "Database error occurred.");
        }

        // Attach the list of books and the original keyword to the request
        request.setAttribute("bookList", books);
        request.setAttribute("searchKeyword", keyword);

        // Forward the request to result.jsp to handle the HTML rendering
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }
}