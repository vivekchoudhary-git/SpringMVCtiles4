<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="v" %>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<v:form action="ulogin.do" commandName="log">
<table border="3" bgcolor="purple" align="center">
<tr><td>UID</td><td><v:input path="uid"/></td></tr>
<tr><td>Password</td><td><v:password path="password"/></td></tr>
<tr><td><input type="submit" value="Enter"></td></tr>
</table>

</v:form>
</body>
</html>