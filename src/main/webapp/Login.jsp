<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
	h1{
		color:purple;
	}
	h3{
		color:blue;
	}
	.btn{
		margin-top: 20px;
	}
	input[type="submit"] {
		background-color: green;
		color: white;
	}
	.l1{
		color:red;
	}
</style>
</head>
<body>
	<div align="center">
		<h1>Pentagon Space</h1>
		<h3>Login</h3>
		<form action="Login" method="post">
			<%if(request.getAttribute("succcess")!=null){ %>
			<h3 class="l1"><%=request.getAttribute("success")%></h3>
			<%}%>
			<table>
			<tr>
				<td><b>Enter the Email Id:</b></td>
				<td><input type="email" name="mail"></td>
			 </tr>
			 <tr>
		 		<td><br></td>
		 		<td><br></td>
		 	</tr>
		 	<tr>
		 		<td><b>Enter the Password:</b></td>
		 		<td><input type="password" name="password"></td>
			 </tr>
		 	<tr>
		 		<td><br></td>
		 		<td><br></td>
			</tr>
			<tr>
				<td><input class="btn" type="submit" value="Reset Password"></td>
				<td align="right"><a href="Forgot.jsp">Forgot password?</a></td>
			<tr>
				<td><br></td>
				<td><br></td>
			</tr>
			<tr>
				<td>Don't have account?<a href="Signup.jsp">signup</a></td>
			</tr>
			</table>
		</form>
	</div>
</body>
</html>