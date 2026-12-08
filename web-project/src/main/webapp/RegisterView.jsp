<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register page</title>
</head>
<body>

<%@ include file="header.jsp"%>

	<%
	String Succ = (String) request.getAttribute("succes");
	%>

	<div align="center">

		<h1>Registration Form</h1>

		<form action="Registerctrl" method="post">
			<h2 style="color: green"><%=Succ != null ? Succ : ""%>
			</h2>


			<table>

				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="enter you first name"></td>
				</tr>

				<tr>
					<th>Last Name</th>
					<td><input type="text" name="lastName" value=""
						placeholder="enter you last name"></td>
				</tr>

				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="enter you email"></td>
				</tr>

				<tr>
					<th>Password</th>
					<td><input type="password" name="password" value=""
						placeholder="enter you password"></td>
				</tr>

				<tr>
					<th>DOB</th>
					<td><input type="date" name="dob" value=""></td>
				</tr>

				<tr>
					<th>Gender</th>
					<td><select name="gender">
							<option value="">-----select-----</option>
							<option value="Male">Male</option>
							<option value="Female">Female</option>
							<option value="Other">Other</option>
					</select></td>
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