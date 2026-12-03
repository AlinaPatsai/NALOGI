<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Вход</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Вход</h1>
<c:if test="${param.error != null}"><div class="alert alert-danger">Неверный логин или пароль.</div></c:if>
<c:if test="${param.logout != null}"><div class="alert alert-ok">Вы вышли из системы.</div></c:if>
<c:if test="${param.registered != null}"><div class="alert alert-ok">Регистрация успешна. Теперь войдите.</div></c:if>
<div class="card">
<form action="${pageContext.request.contextPath}/login" method="post">
<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
<div class="field">
<label>Логин</label>
<input type="text" name="username" required autofocus>
</div>
<div class="field">
<label>Пароль</label>
<input type="password" name="password" required>
</div>
<div class="actions">
<button type="submit" class="btn">Войти</button>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/register">Регистрация</a>
</div>
</form>
</div>
</div>
</body>
</html>
