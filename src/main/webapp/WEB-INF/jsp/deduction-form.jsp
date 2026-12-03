<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>${deduction.id == 0 ? 'Новый вычет' : 'Редактировать вычет'}</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>${deduction.id == 0 ? 'Новый вычет' : 'Редактировать вычет'}</h1>
<div class="card">
<form:form modelAttribute="deduction" action="${pageContext.request.contextPath}/deductions/save" method="post">
<form:hidden path="id"/>
<div class="field">
<label>Налогоплательщик</label>
<form:select path="taxpayerId" required="required" cssErrorClass="input-error"><option value="">— выберите —</option><form:options items="${taxpayers}" itemValue="id" itemLabel="fullName"/></form:select>
<form:errors path="taxpayerId" cssClass="error"/>
</div>
<div class="field">
<label>Вид вычета</label>
<form:input path="kind" placeholder="Вычет на детей" required="required" maxlength="100" cssErrorClass="input-error"/>
<form:errors path="kind" cssClass="error"/>
</div>
<div class="field">
<label>Сумма</label>
<form:input path="amount" type="number" step="0.01" min="0" required="required" cssErrorClass="input-error"/>
<form:errors path="amount" cssClass="error"/>
</div>
<div class="field">
<label>Год</label>
<form:input path="year" type="number" min="1990" max="2100" required="required" cssErrorClass="input-error"/>
<form:errors path="year" cssClass="error"/>
</div>
<div class="actions">
<button type="submit" class="btn">Сохранить</button>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/deductions">Отмена</a>
</div>
</form:form>
</div>
</div>
</body>
</html>
