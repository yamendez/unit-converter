<%@page contentType="text/html" pageEncoding="UTF-8" import="java.util.*"%>
<%
String result = String.valueOf(request.getAttribute("result"));
Float fromValue = (Float) request.getAttribute("fromValue");
String fromLength = (String) request.getAttribute("selectedLength1");
String toLength = (String) request.getAttribute("selectedLength2");
List<String> unitList = (List<String>) request.getAttribute("unitList");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Unit converter</title>
</head>
<body>
<nav>
    <a href="<%=request.getContextPath()%>/length">Length</a> |
    <a href="<%=request.getContextPath()%>/weight.html">Weight</a> |
    <a href="<%=request.getContextPath()%>/temperature.html">Temperature</a> |
</nav>
<h1>Unit converter</h1>
<form action="<%=request.getContextPath()%>/length" method="post">
    <div>
        <label for="fromLength">From</label>
        <select name="fromLength" id="fromLength">
            <% for(String u: unitList) { %>
                <option value="<%=u%>" <%=u.equals(fromLength)? "selected": ""%> ><%=u%></option>
            <% } %>
        </select>
        <input type="text" id="fromUnit" name="fromUnit" value="<%=fromValue != null? fromValue: 0%>">
    </div>
    <div>
        <label for="toLength">To</label>
        <select name="toLength" id="toLength">
            <% for(String u: unitList) { %>
                <option value="<%=u%>" <%=u.equals(toLength)? "selected": ""%> ><%=u%></option>
            <% } %>
        </select>
        <input type="text" id="toUnit" name="toUnit" value="<%=(result == null || result.equals("null"))? 0.0: result%>">
    </div>
    <input type="submit" value="Calculate">
</form>
</body>
</html>