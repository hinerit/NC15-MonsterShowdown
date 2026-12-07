<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&display=swap" rel="stylesheet">
    <title>Login - Monster Showdown</title>
    <link rel="stylesheet" href="css/reset.css" type="text/css"/>
    <link rel="stylesheet" href="css/main.css" type="text/css"/>
</head>
<body>
<jsp:include page="/fragments/pop-up.jsp"/>
<jsp:include page="/fragments/header.jsp"/>
<form action="${pageContext.request.contextPath}/loginServlet" method="post">
    <label for="email">E-mail:</label>
    <input name="email" type="email" placeholder="la-tua@email.com" required>
    <br>
    <label for="password">Password:</label>
    <input name="password" type="password" placeholder="password" required>
    <br>
    <label for="nome">Nome:</label>
    <input name="nome" type="text" placeholder="Pippo" required>
    <button value="submit">Login</button>
</form>
</body>
</html>
