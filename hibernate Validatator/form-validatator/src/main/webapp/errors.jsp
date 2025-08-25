<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page  isELIgnored="false" %>
<%@ taglib prefix="c" uri = "http://java.sun.com/jsp/jstl/core" %>

<html>
    <body>
    <c:forEach items = "${ errors }" var = "error">
        <h1>${ error }</h1>
    </c:forEach>
    </body>
</html>