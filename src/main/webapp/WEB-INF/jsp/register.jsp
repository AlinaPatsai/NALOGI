<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>Регистрация</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="header.jspf" %>
<div class="container">
<h1>Регистрация</h1>
<div class="card">
<form:form modelAttribute="registrationForm" action="${pageContext.request.contextPath}/register" method="post" id="regForm">
<div class="field">
<label>Логин</label>
<form:input path="username" required="required" pattern="[A-Za-z0-9_]{3,30}" title="3–30 символов: латиница, цифры, _" cssErrorClass="input-error"/>
<form:errors path="username" cssClass="error"/>
</div>
<div class="field">
<label>Email</label>
<form:input path="email" type="email" required="required" maxlength="100" cssErrorClass="input-error"/>
<form:errors path="email" cssClass="error"/>
</div>
<div class="field">
<label>Пароль</label>
<form:password path="password" id="password" required="required" minlength="6" maxlength="72" cssErrorClass="input-error"/>
<form:errors path="password" cssClass="error"/>
</div>
<div class="field">
<label>Повторите пароль</label>
<form:password path="confirmPassword" id="confirmPassword" required="required" cssErrorClass="input-error"/>
<form:errors path="confirmPassword" cssClass="error"/>
</div>
<div class="actions">
<button type="submit" class="btn">Зарегистрироваться</button>
<a class="btn btn-secondary" href="${pageContext.request.contextPath}/login">Уже есть аккаунт</a>
</div>
</form:form>
</div>
<script>
(function () {
  var p = document.getElementById('password'), c = document.getElementById('confirmPassword');
  function check() { c.setCustomValidity(p.value !== c.value ? 'Пароли не совпадают' : ''); }
  p.addEventListener('input', check); c.addEventListener('input', check);
})();
</script>
</div>
</body>
</html>
