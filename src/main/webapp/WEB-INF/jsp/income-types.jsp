<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Виды доходов</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Виды доходов</h1>
<div class="toolbar">
<a class="btn" href="${pageContext.request.contextPath}/income-types/new">+ Добавить</a>
</div>
<c:choose>
<c:when test="${empty types}">
<div class="card empty">Справочник пуст. Нажмите «Добавить».</div>
</c:when>
<c:otherwise>
<table>
<thead>
<tr><th>ID</th><th>Название</th><th>Ставка, %</th><th>Действия</th></tr>
</thead>
<tbody>
<c:forEach var="t" items="${types}">
<tr>
<td>${t.id}</td>
<td>${t.name}</td>
<td>${t.taxRate}</td>
<td class="actions">
<a class="btn btn-sm" href="${pageContext.request.contextPath}/income-types/edit/${t.id}">Изменить</a>
<form action="${pageContext.request.contextPath}/income-types/delete/${t.id}" method="post" onsubmit="return confirm('Удалить запись?');">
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
