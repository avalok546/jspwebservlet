<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register Page</title>
</head>
<body>

	<%@ include file="header.jsp"%>

	<%
	String _succ = (String) request.getAttribute("succ");
	String _err = (String) request.getAttribute("err");
	%>

	<div align="center">

		<h1>Registration Form</h1>

		<h3 style="color: green">
			<%=_succ != null ? _succ : ""%>
		</h3>

		<h3 style="color: red">
			<%=_err != null ? _err : ""%>
		</h3>

		<form action="Registerctrl" method="post">

			<table>

				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" required></td>
				</tr>

				<tr>
					<th>Last Name</th>
					<td><input type="text" name="lastName" required></td>
				</tr>

				<tr>
					<th>Login</th>
					<td><input type="email" name="login" required></td>
				</tr>

				<tr>
					<th>Password</th>
					<td><input type="password" name="password" required></td>
				</tr>

				<tr>
					<th>DOB</th>
					<td><input type="date" name="dob" required></td>
				</tr>



				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="save">
					</td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="footer.jsp"%>

</body>
</html>
