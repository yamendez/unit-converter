<%@page contentType="text/html" pageEncoding="UTF-8" import="java.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<jsp:include page="layout/header.jsp"/>

<form action="${pageContext.request.contextPath}/length" method="post">
    <div>
        <label for="fromLength">From</label>
        <select name="fromLength" id="fromLength">
          <c:forEach items="${unitList}" var="u">
            <option value="${u}" ${u.equals(selectedFromLength)? "selected": ""} > ${u} </option>
          </c:forEach>
        </select>
        <input type="text" id="fromUnit" name="fromUnit" placeholder="0.0" value="${fromValue != null? fromValue: ""}">
    </div>
    <div>
        <label for="toLength">To</label>
        <select name="toLength" id="toLength">
          <c:forEach items="${unitList}" var="u">
            <option value="${u}" ${u.equals(selectedToLength)? "selected": ""} > ${u} </option>
          </c:forEach>
        </select>
        <input type="text" id="toUnit" name="toUnit" placeholder="0.0" value="${(result == null || result.equals("null"))? "": result}">
    </div>
    <input type="submit" value="Calculate">
</form>

<jsp:include page="layout/footer.jsp"/>