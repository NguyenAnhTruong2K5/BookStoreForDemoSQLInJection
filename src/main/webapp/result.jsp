 <%@ page contentType="text/html;charset=UTF-8" language="java" %>
 <%-- Import the required Java classes --%>
 <%@ page import="java.util.List" %>
 <%@ page import="models.Book" %>

 <html>
 <head>
     <title>Search Results</title>
     <style>
         body { font-family: Arial, sans-serif; margin: 40px; }
         .book-list { list-style-type: none; padding: 0; }
         .book-item { background: #f9f9f9; border: 1px solid #ddd; margin: 10px 0; padding: 15px; border-radius: 5px; width: 400px; }
         .error { color: red; font-weight: bold; }
         .price { color: green; font-weight: bold; }
         .back-link { display: inline-block; margin-top: 20px; padding: 10px 15px; background: #007bff; color: white; text-decoration: none; border-radius: 4px; }
         .back-link:hover { background: #0056b3; }
     </style>
 </head>
 <body>
     <%
         // 1. Fetch the data passed from the SearchServlet
         String keyword = (String) request.getAttribute("searchKeyword");
         List<Book> bookList = (List<Book>) request.getAttribute("bookList");
         String errorMsg = (String) request.getAttribute("error");
     %>

     <h2>Search Results for: "<%= (keyword != null) ? keyword : "" %>"</h2>

     <%-- 2. Display an error message if the database connection failed --%>
     <% if (errorMsg != null) { %>
         <p class="error"><%= errorMsg %></p>
     <% } %>

     <%-- 3. Loop through the books and display them --%>
     <ul class="book-list">
         <%
             // Check if the list exists and has items
             if (bookList != null && !bookList.isEmpty()) {
                 // Loop through each Book object
                 for (Book book : bookList) {
         %>
                     <li class="book-item">
                         <h3 style="margin-top: 0;"><%= book.getTitle() %></h3>
                         <p style="margin: 5px 0;">Author: <%= book.getAuthor() %></p>
                         <p style="margin: 5px 0;" class="price">$<%= book.getPrice() %></p>
                     </li>
         <%
                 }
             } else if (errorMsg == null) {
         %>
                 <%-- If no books were found (and there wasn't a DB error) --%>
                 <p>No books found matching your search.</p>
         <%
             }
         %>
     </ul>

     <%-- 4. A button to go back to the search page.
          Notice it links to "search" (the Servlet's doGet method), not "search.jsp"! --%>
     <a href="search" class="back-link">Search Again</a>

 </body>
 </html>