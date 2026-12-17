<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	
	 <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>


	<form:form modelAttribute="p" action="update" method="post"
		enctype="multipart/form-data">

    Product Id:
    <form:input path="pid" />
		<br />

    Product Name:
    <form:input path="pname" />
		<form:errors path="pname" />
		<br />

    Qty:
    <form:input path="qty" />
		<form:errors path="qty" />
		<br />

    Price:
    <form:input path="price" />
		<form:errors path="price" />
		<br />

    MfgDate:
    <form:input path="mfgdate" type="date" />
		<form:errors path="mfgdate" />
		<br />


    Image:
    <input type="file" name="image" />
		<form:errors path="imagefilename" />
		<br />
		<br />

		<button type="submit">update Product</button>

	</form:form>

</body>
</html>