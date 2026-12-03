<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Налоговый учёт</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Система налогового учёта</h1>
<div class="card">
<p>Учёт налогоплательщиков, доходов и вычетов, расчёт налога за год.</p>
<c:if test="${!authed}">
<p>Чтобы рассчитывать налог и вести историю расчётов, <a href="${pageContext.request.contextPath}/login">войдите</a> или <a href="${pageContext.request.contextPath}/register">зарегистрируйтесь</a>.</p>
</c:if>
<c:if test="${roleUser}">
<p>Здравствуйте, <b><c:out value="${currentUser}"/></b>! Перейдите к <a href="${pageContext.request.contextPath}/tax-calculation">расчёту налога</a> или откройте <a href="${pageContext.request.contextPath}/cabinet">личный кабинет</a>.</p>
</c:if>
<c:if test="${roleAdmin}">
<p>Вы вошли как администратор: <a href="${pageContext.request.contextPath}/admin">панель администратора</a>.</p>
</c:if>
</div>
<div class="menu-grid">
<a class="menu-card" href="${pageContext.request.contextPath}/catalog"><h2>Каталог</h2><p>Виды доходов и налоговые ставки</p></a>
</div>
</div>
</body>
</html>
