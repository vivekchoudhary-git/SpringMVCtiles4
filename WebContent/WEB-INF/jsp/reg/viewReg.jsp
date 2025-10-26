<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="jstl" %>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
this page name is viewReg
<table border="4" bgcolor="yellow">
<tr><th>RID</th><th>District</th><th>Name</th><th>Phone</th><th>State</th></tr>

<jstl:forEach items="${comb}" var="w">                            <!-- var must only have one character eg='w'  and not 'ob' or anything else by vivek -->
<tr>                                     
<td><jstl:out value="${w.rid}"></jstl:out></td>
<td><jstl:out value="${w.distName}"></jstl:out></td>
<td><jstl:out value="${w.name}"></jstl:out></td>
<td><jstl:out value="${w.phone}"></jstl:out></td>
<td><jstl:out value="${w.stateName}"></jstl:out></td>
</tr>
</jstl:forEach>

</table>
</body>
</html>