<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet" >
<title>List Todos</title>

</head>
<body>
<div class="container">
	<h1>Enter Todo Details</h1>
	
	<form method="post">
	<input type="text" name ="description" placeholder="Enter Description">
	<input type ="submit" class="btn btn-success">
	</form>
	
</div>
<script src="webjars/bootstrap/5.1.3/js/bootstrap.min.js"></script>
<script src="webjars/jquery/3.6.0/jquery.min.js"></script>
			
</body>
</html>