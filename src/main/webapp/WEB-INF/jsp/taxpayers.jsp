<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Налогоплательщики</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Налогоплательщики</h1>
<div class="toolbar">
<a class="btn" href="${pageContext.request.contextPath}/taxpayers/new">+ Добавить</a>
</div>
<c:choose>
<c:when test="${empty taxpayers}">
<div class="card empty">Пока ни одного налогоплательщика. Нажмите «Добавить».</div>
</c:when>
<c:otherwise>
<table>
<thead>
<tr><th>ID</th><th>ФИО</th><th>ИНН</th><th>Детей</th><th>Действия</th></tr>
</thead>
<tbody>
<c:forEach var="t" items="${taxpayers}">
<tr>
<td>${t.id}</td>
<td>${t.fullName}</td>
<td>${t.inn}</td>
<td>${t.children}</td>
<td class="actions">
<a class="btn btn-sm" href="${pageContext.request.contextPath}/taxpayers/edit/${t.id}">Изменить</a>
<form action="${pageContext.request.contextPath}/taxpayers/delete/${t.id}" method="post" onsubmit="return confirm('Удалить запись?');">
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
