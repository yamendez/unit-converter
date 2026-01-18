<%@page contentType="text/html" pageEncoding="UTF-8" import="java.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<jsp:include page="layout/header.jsp"/>

<form action="${pageContext.request.contextPath}/weight" method="post">
    <div>
        <label for="fromWeight">From</label>
        <select name="fromWeight" id="fromWeight">
          <c:forEach items="${unitList}" var="u">
            <option value="${u}" ${u.equals(selectedWeightFrom)? "selected": ""} > ${u} </option>
          </c:forEach>
        </select>
        <input type="text" id="fromUnit" name="fromUnit" value="${fromValue != null? fromValue: 0.0}" >
    </div>
    <div>
        <label for="toWeight">To</label>
        <select name="toWeight" id="toWeight">
          <c:forEach items="${unitList}" var="u">
            <option value="${u}" ${u.equals(selectedWeightTo)? "selected": ""} > ${u} </option>
          </c:forEach>
        </select>
        <input type="text" id="toUnit" name="toUnit" value="${(result == null || result.equals("null"))? 0.0: result}" >
    </div>
    <input type="submit" value="Calculate">
</form>

<jsp:include page="layout/footer.jsp"/>