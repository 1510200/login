<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<h2>Update here....</h2>
<form action="updateReg" method="post">
	<table border="1">
		<tr>
			<td>id</td>
			<td><input type="text" name="id" value="<%=request.getAttribute("id")%>"/></td>
		</tr>
		<tr>
			<td>Name</td>
			<td><input type="text" name="name" value="<%=request.getAttribute("name")%>"/></td>
		</tr>
		<tr>
			<td>Course</td>
			<td><input type="text" name="course" value="<%=request.getAttribute("course")%>"/></td>
		</tr>
		<tr>
			<td>Email</td>
			<td><input type="text" name="email" value="<%=request.getAttribute("email")%>"/></td>
		</tr>
		<tr>
			<td>Mobile</td>
			<td><input type="text" name="mobile" value="<%=request.getAttribute("mobile")%>"/></td>
		</tr>
		<tr>
			<td><input type="submit" value="update"/></td>
		
		</tr>
	</table>
	<!-- on the other hand we can also use her on the place of table we can use <pre> tag -->
</form>
</body>
</html>