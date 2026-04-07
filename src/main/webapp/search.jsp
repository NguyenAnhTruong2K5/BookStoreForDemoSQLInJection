<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Search Books</title>
</head>
<body>
    <h2>Search Our Library</h2>

    <form action="search" method="POST">
        <input type="text" name="keyword" placeholder="Enter book title..." required>
        <button type="submit">Find</button>
    </form>
</body>
</html>