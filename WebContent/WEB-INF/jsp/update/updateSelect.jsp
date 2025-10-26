<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="spring" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="jstl" %>
    
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<spring:form action="updateOpen.do" modelAttribute="ridBind">
<table border="4" bgcolor="cyan">
 <tr><td>Update This RID</td>
<td><spring:select path="rid">                                                              <!-- notice this by vivek -->
<spring:option value="0" label="Select RID"></spring:option>
<spring:options items="${ridd}" itemValue="rid" itemLabel="rid"/>
</spring:select></td></tr>
<tr><td><input type="submit" value="Update"></td></tr>
</table>
</spring:form>

</body>
</html>