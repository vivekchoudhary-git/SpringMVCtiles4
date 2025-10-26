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
<f:form action="deleteThis.do" modelAttribute="deleteRidBind">
<table border="4" bgcolor="grey">
<tr><td>Select RID to Delete</td>
<td><f:select path="rid">
<f:option value="0">select rid</f:option>
<f:options items="${regListBind}" itemValue="rid" itemLabel="rid"/>
</f:select></td>
</tr>
<tr><td><input type="submit"></td></tr>
</table>
</f:form>
</body>
</html>