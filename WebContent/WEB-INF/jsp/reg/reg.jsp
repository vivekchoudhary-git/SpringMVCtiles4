<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="v" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="j" %>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>

<script src="http://localhost:8080/SpringMVCtiles4/js/jquery-1.7.2.min.js"></script>                    <!--  // for webservice -->

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>

<script type="text/javascript">

function getDist() {
	
	var sc = document.getElementById("stCode").value;
	alert("statecode"+sc);
	$("#dtCode").empty();                                                                                      /* // it will empty existing selected state code to select new selected code by vivek */
	$.ajax({                                                                                                      /*  // id is written after # symbol */
				url : "http://localhost:8080/SpringMVCtiles4/dist.do?stateCode="+sc,             /* remember the syntax */
				type : "GET",
				contentType : "application/json",                                                        /*  //it tells server that we are sending request in json data format */
				dataType : 'json',

				success : function(d) {
					
            alert("hi"+d);
					for (var i = 0; i <d.length; i++) {
						val = new Option(d[i].distName,                                      /* // here distName acts like key and distCode as value when we select key i.e distName it sends value as distCode by vivek */
								d[i].distCode);
						$('#dtCode').append(val);
						//$('#tbodyId').append(html1);
					}
				},

				error : function(jqXHR, exception) {
					console.log(exception);
				}
			});
	
	
}

</script>
</head>
<body>
<v:form action="regSub.do" commandName="regBind">
<table  border="4" bgcolor="maroon">
<tr><td>State Name</td>
<td><v:select path="stateCode" id="stCode" onchange="getDist()" >
<v:option value="0" >Select Your State</v:option>
<v:options items="${statList}" itemValue="stateCode" itemLabel="stateName"/>
</v:select></td></tr>
<tr><td>District Name</td><td><v:select path="distCode" id="dtCode"></v:select></td></tr>
<tr><td>Name</td><td><v:input path="name"/></td></tr>
<tr><td>Phone Number</td><td><v:input path="phone"/></td></tr>
<tr><td><input type="submit"></td></tr>
</table>
</v:form>
</body>
</html>

                                                                             <!--   NOTES:
            So, val becomes a new Option object with the district name (d[i].distName) as its display text and the district code (d[i].distCode) as its value. 
            This object is then used to populate the dropdown select element.          -->                                                          
 
