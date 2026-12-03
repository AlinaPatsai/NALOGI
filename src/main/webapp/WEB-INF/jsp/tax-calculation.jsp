<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>Расчёт налога</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Расчёт налога</h1>
<div class="card">
<form:form modelAttribute="form" action="${pageContext.request.contextPath}/tax-calculation" method="post">
<div class="field">
<label>Налогоплательщик</label>
<form:select path="taxpayerId" required="required" cssErrorClass="input-error"><form:option value="" label="— выберите —"/><form:options items="${taxpayers}" itemValue="id" itemLabel="fullName"/></form:select>
<form:errors path="taxpayerId" cssClass="error"/>
</div>
<div class="field">
<label>Год</label>
<form:input path="year" type="number" min="1990" max="2100" required="required" cssErrorClass="input-error"/>
<form:errors path="year" cssClass="error"/>
</div>
<div class="actions">
<button type="submit" class="btn">Рассчитать</button>
</div>
</form:form>
</div>
<c:if test="${not empty result}">
<h2>Результат: ${result.taxpayer.fullName}, ${result.year} год</h2>
<table class="result-table">
<tr><td>Сумма доходов</td><td>${result.totalIncome}</td></tr>
<tr><td>Налог до вычетов</td><td>${result.totalTax}</td></tr>
<tr><td>Сумма вычетов</td><td>${result.totalDeductions}</td></tr>
<tr class="total-row"><th>Итого к уплате</th><th>${result.finalTax}</th></tr>
</table>
<p class="hint">Расчёт сохранён в <a href="${pageContext.request.contextPath}/cabinet">личном кабинете</a>.</p>
</c:if>
</div>
</body>
</html>
