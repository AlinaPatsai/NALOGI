<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Доходы</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Доходы</h1>
<div class="toolbar">
<a class="btn" href="${pageContext.request.contextPath}/incomes/new">+ Добавить</a>
</div>
<c:choose>
<c:when test="${empty incomes}">
<div class="card empty">Пока нет доходов. Нажмите «Добавить».</div>
</c:when>
<c:otherwise>
<table>
<thead>
<tr><th>ID</th><th>Налогоплательщик</th><th>Вид дохода</th><th>Сумма</th><th>Год</th><th>Действия</th></tr>
</thead>
<tbody>
<c:forEach var="i" items="${incomes}">
<tr>
<td>${i.id}</td>
<td>${i.taxpayerName}</td>
<td>${i.incomeTypeName}</td>
<td>${i.amount}</td>
<td>${i.year}</td>
<td class="actions">
<a class="btn btn-sm" href="${pageContext.request.contextPath}/incomes/edit/${i.id}">Изменить</a>
<form action="${pageContext.request.contextPath}/incomes/delete/${i.id}" method="post" onsubmit="return confirm('Удалить запись?');">
<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
<button type="submit" class="btn btn-sm btn-danger">Удалить</button>
</form>
</td>
</tr>
</c:forEach>
</tbody>
</table>
</c:otherwise>
</c:choose>
</div>
</body>
</html>
