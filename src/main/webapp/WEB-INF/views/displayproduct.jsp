<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	 <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<h2>Show All Products</h2>

	<table border="2">
		<tr>
			<th>Product Id</th>
			<th>Product Name</th>
			<th>Quantity</th>
			<th>Price</th>
			<th>Mfgdate</th>			
			<th>image file name</th>
			<th>action</th>
		</tr>
		<c:forEach var="prod" items="${plist}">
			<tr>
				<td>${prod.pid}</td>
				<td>${prod.pname}</td>
				<td>${prod.qty}</td>
				<td>${prod.price }</td>
				<td>${prod.mfgdate }</td>
				<td><img
					src="http://localhost:8080${pageContext.request.contextPath}/product/image/${prod.imagefilename}"
					width="100" height="100"></img></td>
				<td><a href="editproduct/${prod.pid}">edit</a>/ <a
					href="deleteproduct/${prod.pid}">delete</a></td>
			</tr>

		</c:forEach>

	</table>
	<a href="addproduct">Add new Product</a>


</body>
</html>