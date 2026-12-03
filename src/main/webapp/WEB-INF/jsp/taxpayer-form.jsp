<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>${taxpayer.id == 0 ? 'Новый налогоплательщик' : 'Редактировать налогоплательщика'}</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>${taxpayer.id == 0 ? 'Новый налогоплательщик' : 'Редактировать налогоплательщика'}</h1>
<div class="card">
<form:form modelAttribute="taxpayer" action="${pageContext.request.contextPath}/taxpayers/save" method="post">
<form:hidden path="id"/>
<div class="field">
<label>ФИО</label>
<form:input path="fullName" required="required" minlength="2" maxlength="150" cssErrorClass="input-error"/>
<form:errors path="fullName" cssClass="error"/>
</div>
<div class="field">
<label>ИНН</label>
<form:input path="inn" required="required" pattern="(\d{10}|\d{12})" title="10 или 12 цифр" cssErrorClass="input-error"/>
<form:errors path="inn" cssClass="error"/>
</div>
<div class="field">
<label>Количество детей</label>
<form:input path="children" type="number" min="0" max="30" cssErrorClass="input-error"/>
<form:errors path="children" cssClass="error"/>
</div>
<div class="actions">
<button type="submit" class="btn">Сохранить</button>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/taxpayers">Отмена</a>
</div>
</form:form>
</div>
</div>
</body>
</html>
