<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>

</head>
<body>
	<%@ include file="header.jsp" %>
	
	<div class="row">
		<div class="col-sm-4"></div>
		<div class="col-sm-4">
		<h2>Profile Edit Form</h2><br>
			<form action="/saveprofile/${student.id}" method="post">
				<input type="text" name="fullname" placeholder="Enter Your Name" class="form-control mb-2" value="${student.fullname}">
				<input type="email" name="email" placeholder="Enter Your Email" class="form-control mb-2" value="${student.email}">
				<input type="text" name="password" placeholder="Enter Your Password" class="form-control mb-2" value="${student.password}">
				<textarea placeholder="Enter Your Address" class="form-control mb-2" name="address">${student.address}</textarea>
				<button type="submit" class="btn btn-success">Submit</button>
			</form>
		</div>
		<div class="col-sm-4"></div>
	</div>
	
	
	
</body>
</html>