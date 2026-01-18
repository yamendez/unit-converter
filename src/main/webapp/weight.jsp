<%@page contentType="text/html" pageEncoding="UTF-8" import="java.util.*"%>
<%
List<String> unitList = (List<String>) request.getAttribute("unitList");
String fromWeight = (String) request.getAttribute("selectedWeightFrom");
String toWeight = (String) request.getAttribute("selectedWeightTo");
String result = String.valueOf(request.getAttribute("result"));
Float fromValue = (Float) request.getAttribute("fromValue");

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
    <a href="<%=request.getContextPath()%>/weight">Weight</a> |
    <a href="temperature.html">Temperature</a> |
</nav>
<h1>Unit converter</h1>
<form action="<%=request.getContextPath()%>/weight" method="post">
    <div>
        <label for="fromWeight">From</label>
        <select name="fromWeight" id="fromWeight">
            <% for(String u: unitList) { %>
                <option value="<%=u%>" <%=u.equals(fromWeight)? "selected": ""%> ><%=u%></option>
            <% } %>
        </select>
        <input type="text" id="fromUnit" name="fromUnit" value="<%=fromValue != null? fromValue: 0%>" >
    </div>
    <div>
        <label for="toWeight">To</label>
        <select name="toWeight" id="toWeight">
            <% for(String u: unitList) { %>
                <option value="<%=u%>" <%=u.equals(toWeight)? "selected": ""%> ><%=u%></option>
            <% } %>
        </select>
        <input type="text" id="toUnit" name="toUnit" value="<%=(result == null || result.equals("null"))? 0.0: result%>" >
    </div>
    <input type="submit" value="Calculate">
</form>
</body>
</html>