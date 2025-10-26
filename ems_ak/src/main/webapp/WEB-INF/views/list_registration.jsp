<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>List Registration</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<h2>All registration</h2>
<h3><% 
if(request.getAttribute("updateStatus")!=null){
	out.println(request.getAttribute("updateStatus"));
}

%> </h3>
	<table border="1">
		<tr> 
			<th>ID</th>
			<th>Name</th>
			<th>Course</th>
			<th>Email</th>
			<th>Mobile</th>
			<th>Delete</th>
			<th>Update</th>
		</tr>
	
	<% 
	ResultSet result =(ResultSet)request.getAttribute("res");
	while(result.next()){  
	%>
	  <tr>
			<td>
				<%=result.getInt(1)%>
			</td>
			<td>
				<%=result.getString(2)%>
			</td>
			<td>
				<%=result.getString(3)%>
			</td>
			<td>
				<%=result.getString(4)%>
			</td>
			<td>
				<%=result.getString(5)%>
			</td>
			<td> <a href="deleteReg?id=<%=result.getInt(1)%>">delete</a></td>
			<td> <a href="updateReg?id=<%=result.getInt(1)%>">update</a></td>
	  </tr>
		
	<% 
	}
	%>
</table>

</body>
</html>