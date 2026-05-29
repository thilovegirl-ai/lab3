<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>OE Entertainment</title>
</head>
<body>
    <%
        // Chuyển hướng đến HomeServlet
        response.sendRedirect(request.getContextPath() + "/home");
    %>
</body>
</html>