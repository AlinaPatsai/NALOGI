<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>${type.id == 0 ? 'Новый вид дохода' : 'Редактировать вид дохода'}</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>${type.id == 0 ? 'Новый вид дохода' : 'Редактировать вид дохода'}</h1>
<div class="card">
<form:form modelAttribute="type" action="${pageContext.request.contextPath}/income-types/save" method="post">
<form:hidden path="id"/>
<div class="field">
<label>Название</label>
<form:input path="name" required="required" maxlength="100" cssErrorClass="input-error"/>
<form:errors path="name" cssClass="error"/>
</div>
<div class="field">
<label>Ставка, %</label>
<form:input path="taxRate" type="number" step="0.01" min="0" max="100" required="required" cssErrorClass="input-error"/>
<form:errors path="taxRate" cssClass="error"/>
</div>
<div class="actions">
<button type="submit" class="btn">Сохранить</button>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/income-types">Отмена</a>
</div>
</form:form>
</div>
</div>
</body>
</html>
