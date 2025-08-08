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
	input[type="submit"] {
		background-color: blue;
		color: white;
	}
	.btn2{
		margin-top: 20px;
	}
	.l1{
		color:red;
	}
</style>
</head>
<body>
	<div align="center">
	<h1>Pentagon Space</h1>
	<h3>Application Form</h3>
	<form action="Signup" method="post">
		<%if(request.getAttribute("error")!=null){ %>
		<h3 class="l1"><%=request.getAttribute("error")%></h3>
		<%}%>
	<table>
		<tr>
			<td>Enter Your Name:</td>
			<td><input type="text" name="namel"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		 </tr>
		<tr>
			<td>Enter the Phone Number:</td>
			<td><input type="text" name="phone"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>
			<td>Enter the Email ID:</td>
			<td><input type="email" name="mail"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>
			<td>Enter the Branch:</td>
			<td><input type="text" name="branch"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>
			<td>Enter the Location:</td>
			<td><input type="text" name="location"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>
			<td>Enter the Password:</td>
			<td><input type="password" name="password"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>	
			<td>Confirm the Password:</td>
			<td><input type="password" name="confirm"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>
			<td><input type="submit" value="Create Account"></td>
		</tr>
		<tr>
		 	<td><br></td>
		 	<td><br></td>
		</tr>
		<tr>
			<td>Have an account?<a href="Login.jsp">Login</a></td>
		</tr>
	</table>
	</form>
	</div>
</body>
</html>