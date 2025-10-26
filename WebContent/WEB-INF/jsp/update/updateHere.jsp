<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="f" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="jstl" %>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<f:form  action="saveUpdate.do" modelAttribute="upBind">                                                   <!-- dont forget to write .do -->
<table border="4" bgcolor="cyan">
<tr><td>RID</td><td><f:input path="rid" value="${comBind.rid}" readonly="true"/></td></tr>
<tr><td>State</td><td> ${comBind.stateName}<f:hidden path="stateCode"/></td></tr>
<tr><td>District</td><td> ${comBind.distName}<f:hidden path="distCode"/></td></tr>
<tr><td>Name</td><td><f:input path="name" value="${comBind.name}" /></td></tr>
<tr><td>Phone</td><td><f:input path="phone" value="${comBind.phone}" readonly="true"/></td></tr>
<tr><td><input type="submit"></td></tr>
</table>
</f:form>
</body>
</html>