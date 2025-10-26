<%-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%> --%>
    
    <%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
    
<!-- <!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd"> -->
<html>
<head>
<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">  -->              <!--   notice- this is different from veerpal sir alayout.jsp by vivek -->
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body style="margin: 0px;">
<table width="100%" height="100%" cellspacing="6">
<tr><td colspan="2"  bgcolor="yellow"  height="10%"><tiles:insertAttribute name="ah"></tiles:insertAttribute></td></tr>
<tr><td bgcolor="cyan" width="20%" height="80%"><tiles:insertAttribute name="am"></tiles:insertAttribute></td><td bgcolor="grey"><tiles:insertAttribute name="ab"></tiles:insertAttribute></td></tr>
<tr><td colspan="2" bgcolor="green" ><tiles:insertAttribute name="af"></tiles:insertAttribute></td></tr>
</table>
</body>
</html>


                       <!--                                                               NOTE :
                         layout.jsp file is different from other jsp files kindly notice the details and dont use normal jsp file to create layout jsp by vivek  -->                                                          