
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="jstl" uri="jakarta.tags.core" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

    <ul>
        <c:forEach items="${strings}" var="string">
            <li>${string}</li>
        </c:forEach>
    </ul>


    <form action="/greeting" method="post">
        <input type="text" name="name" placeholder="Name">
        <button>Submit</button>
    </form>

<jstl:if test="${message != null}">
    <p>${message}</p>
</jstl:if>


</body>
</html>
