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

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    // Handle GET (URL: /search?keyword=...)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        handleSearch(request, response);
    }

    // Handle POST (form submit)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        handleSearch(request, response);
    }

    // 🔥 Shared logic for both GET & POST
    private void handleSearch(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        // If user just opens /search without keyword → show search page
        if (keyword == null || keyword.trim().isEmpty()) {
            request.getRequestDispatcher("/search.jsp").forward(request, response);
            return;
        }

        List<Book> books = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

//            String sql = "SELECT * FROM books WHERE title LIKE ?";
//            PreparedStatement pstmt = conn.prepareStatement(sql);
//            pstmt.setString(1, "%" + keyword + "%");

            String sql = "SELECT * FROM books WHERE title LIKE '%" + keyword + "%'";
            System.out.println("Executing SQL: " + sql);

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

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

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("bookList", books);
        request.setAttribute("searchKeyword", keyword);

        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }
}