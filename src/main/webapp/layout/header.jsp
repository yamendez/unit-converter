<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <title>Unit converter</title>
</head>
<body>
<ul class="nav nav-pills justify-content-center">
  <li class="nav-item">
    <a class="nav-link ${pageContext.request.requestURI.equals("/unit-converter/index.jsp")? "active":""}" aria-current="page" href="${pageContext.request.contextPath}/length">Length</a>
  </li>
  <li class="nav-item">
    <a class="nav-link ${pageContext.request.requestURI.equals("/unit-converter/weight.jsp")? "active":""}" href="${pageContext.request.contextPath}/weight">Weight</a>
  </li>
  <li class="nav-item">
    <a class="nav-link ${pageContext.request.requestURI.equals("/unit-converter/temperature.jsp")? "active":""}" href="${pageContext.request.contextPath}/temperature">Temperature</a>
  </li>
</ul>
<div class="container-md text-center">
<h1>Unit converter</h1>