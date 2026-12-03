<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Вычеты</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Вычеты</h1>
<div class="toolbar">
<a class="btn" href="${pageContext.request.contextPath}/deductions/new">+ Добавить</a>
</div>
<c:choose>
<c:when test="${empty deductions}">
<div class="card empty">Пока нет вычетов. Нажмите «Добавить».</div>
</c:when>
<c:otherwise>
<table>
<thead>
<tr><th>ID</th><th>Налогоплательщик</th><th>Вид</th><th>Сумма</th><th>Год</th><th>Действия</th></tr>
</thead>
<tbody>
<c:forEach var="d" items="${deductions}">
<tr>
<td>${d.id}</td>
<td>${d.taxpayerName}</td>
<td>${d.kind}</td>
<td>${d.amount}</td>
<td>${d.year}</td>
<td class="actions">
<a class="btn btn-sm" href="${pageContext.request.contextPath}/deductions/edit/${d.id}">Изменить</a>
<form action="${pageContext.request.contextPath}/deductions/delete/${d.id}" method="post" onsubmit="return confirm('Удалить запись?');">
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
