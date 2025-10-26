<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<h2>Register here....</h2>
<form action="savereg" method="post">
	<table border="1">
		<tr>
			<td>Name</td>
			<td><input type="text" name="name"/></td>
		</tr>
		<tr>
			<td>Course</td>
			<td><input type="text" name="course"/></td>
		</tr>
		<tr>
			<td>Email</td>
			<td><input type="text" name="email"/></td>
		</tr>
		<tr>
			<td>Mobile</td>
			<td><input type="text" name="mobile"/></td>
		</tr>
		<tr>
			<td><input type="submit" value="register"/></td>
		
		</tr>
	</table>
	<!-- on the other hand we can also use her on the place of table we can use <pre> tag -->
</form>
</body>
</html>