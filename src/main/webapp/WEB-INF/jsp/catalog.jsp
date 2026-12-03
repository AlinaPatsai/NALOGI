<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Каталог видов доходов</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Каталог: виды доходов и ставки</h1>
<c:choose>
<c:when test="${empty types}"><div class="card empty">Каталог пока пуст.</div></c:when>
<c:otherwise>
<table>
<thead><tr><th>Вид дохода</th><th>Ставка, %</th></tr></thead>
<tbody>
<c:forEach var="t" items="${types}"><tr><td>${t.name}</td><td>${t.taxRate}</td></tr></c:forEach>
</tbody>
</table>
</c:otherwise>
</c:choose>
<c:if test="${!authed}">
<p class="hint">Расчёт налога доступен после <a href="${pageContext.request.contextPath}/login">входа</a>.</p>
</c:if>
<c:if test="${roleUser}">
<p class="hint"><a class="btn" href="${pageContext.request.contextPath}/tax-calculation">Рассчитать налог</a></p>
</c:if>
</div>
</body>
</html>
