<%@page contentType="text/html" pageEncoding="UTF-8" import="java.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<jsp:include page="layout/header.jsp"/>

<form action="${pageContext.request.contextPath}/temperature" method="post">
  <div>
    <label for="fromTemp">From</label>
    <select name="fromTemp" id="fromTemp">
      <c:forEach items="${unitList}" var="u">
        <option value="${u}" ${u.equals(selectedFromTemp)? "selected": ""} >  ${u} </option>
      </c:forEach>
    </select>
    <input type="text" id="fromUnit" name="fromUnit" placeholder="0.0" value="${fromValue != null? fromValue: ""}" >
  </div>
  <div>
    <label for="toTemp">To</label>
    <select name="toTemp" id="toTemp">
      <c:forEach items="${unitList}" var="u">
        <option value="${u}" ${u.equals(selectedToTemp)? "selected": ""} > ${u} </option>
      </c:forEach>
    </select>
    <input type="text" id="toUnit" name="toUnit" placeholder="0.0" value="${(result == null || result.equals("null"))? "": result}" >
  </div>
  <input type="submit" value="Calculate">
</form>

<jsp:include page="layout/footer.jsp"/>