<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"/><title>Register</title></head>
<body>
<h2>Register</h2>
<c:if test="${not empty alert}"> <!-- nếu bạn chưa muốn dùng JSTL thì dùng scriptlet: -->
</c:if>

<% if (request.getAttribute("alert") != null) { %>
  <p style="color:red"><%= request.getAttribute("alert") %></p>
<% } %>

<form action="${pageContext.request.contextPath}/register" method="post">
    Email: <input type="email" name="email" required /><br/>
    Username: <input type="text" name="username" required /><br/>
    Fullname: <input type="text" name="fullname" /><br/>
    Password: <input type="password" name="password" required /><br/>
    Phone: <input type="text" name="phone" /><br/>
    <button type="submit">Register</button>
</form>
<p><a href="${pageContext.request.contextPath}/login">Login</a></p>
</body>
</html>