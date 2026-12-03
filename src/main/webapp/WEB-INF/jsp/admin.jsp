<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
<title>Панель администратора</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Панель администратора</h1>
<div class="menu-grid">
<a class="menu-card" href="${pageContext.request.contextPath}/taxpayers">
<h2>Налогоплательщики</h2>
<p>Список, создание, редактирование, удаление</p>
</a>
<a class="menu-card" href="${pageContext.request.contextPath}/income-types">
<h2>Виды доходов</h2>
<p>Справочник видов доходов и ставок</p>
</a>
<a class="menu-card" href="${pageContext.request.contextPath}/incomes">
<h2>Доходы</h2>
<p>Доходы налогоплательщиков по годам</p>
</a>
<a class="menu-card" href="${pageContext.request.contextPath}/deductions">
<h2>Вычеты</h2>
<p>Льготы и налоговые вычеты</p>
</a>
</div>
</div>
</body>
</html>
