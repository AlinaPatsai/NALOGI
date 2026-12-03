<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<html>
<head>
<title>Личный кабинет</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Личный кабинет</h1>
<div class="card">
<p>Логин: <b>${user.username}</b></p>
<p>Email: <b>${user.email}</b></p>
</div>
<h2>История расчётов</h2>
<c:choose>
<c:when test="${empty history}">
<div class="card empty">Расчётов пока нет. <a href="${pageContext.request.contextPath}/tax-calculation">Выполнить расчёт</a></div>
</c:when>
<c:otherwise>
<table>
<thead><tr><th>Дата</th><th>Налогоплательщик</th><th>Год</th><th>Доходы</th><th>Налог</th><th>Вычеты</th><th>К уплате</th></tr></thead>
<tbody>
<c:forEach var="h" items="${history}">
<tr>
<td><fmt:formatDate value="${h.createdAt}" pattern="dd.MM.yyyy HH:mm"/></td>
<td>${h.taxpayerName}</td>
<td>${h.calcYear}</td>
<td>${h.totalIncome}</td>
<td>${h.totalTax}</td>
<td>${h.totalDeductions}</td>
<td>${h.finalTax}</td>
</tr>
</c:forEach>
</tbody>
</table>
</c:otherwise>
</c:choose>
</div>
</body>
</html>
