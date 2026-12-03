<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>403 — доступ запрещён</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<div class="card">
<h1>403 — Доступ запрещён</h1>
<p>У вас недостаточно прав для просмотра этой страницы.</p>
<a class="btn" href="${pageContext.request.contextPath}/">На главную</a>
</div>
</div>
</body>
</html>
