<%@page import="org.apache.jasper.compiler.Node.IncludeDirective"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>login view</title>
</head>
<body>
<%@ include file="header.jsp"%>

	<%
	String succ=(String)request.getAttribute("succes");
	String err=(String)request.getAttribute("error");
	%>

	<div align="center">

		<h1>Login View</h1>
		
		
		<h2 style = "color: green"><%= succ != null ? succ :"" %></h2>
		<h2 style = "color: red"><%= err != null ? err :"" %></h2>
		


		<form action="Loginctrl" method="post">
			<table>
				<tr>
					<th>Login</th>
					<td><input type="text" name="login" value=""
						placeholder="enter you login id"></td>


				</tr>
				<tr>
					<th>Password</th>
					<td><input type="text" name="password" value=""
						placeholder="enter you password "></td>


				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="save"></td>
				</tr>


			</table>
		</form>
	</div>
<%@ include file="footer.jsp"%>
</body>
</html>