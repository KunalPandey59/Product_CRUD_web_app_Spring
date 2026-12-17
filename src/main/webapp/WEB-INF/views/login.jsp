<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<!--  <form action="validate" method="POST">
     
       UserName : <input type="text" name="uname"> 
       Password : <input type="password" name="passwd">
       
       <button type="submit">Submit</button>
     
     </form>  -->

	<form action="${pageContext.request.contextPath}/login/validate" method="post">
		Username: <input type="text" name="uname">
		 Password: <input type="password" name="passwd">
		<button type="submit">Submit</button>
	</form>


</body>
</html>