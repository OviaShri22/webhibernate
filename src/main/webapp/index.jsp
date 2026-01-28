<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Management system</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5 text-center">
    <h2>Employee  Management system</h2>
	<c:out value="${msg}"></c:out>
    <!-- Display Employees -->
    <form action="EmployeeController" method="post" class="mb-3">
        <input type="hidden" name="action" value="display"/>
        <button type="submit" class="btn btn-primary">Display Employees</button>
    </form>
 
    <!-- Insert Employee -->
    <form action="EmployeeController" method="post" class="mb-3">
    <input type="hidden" name="action" value="showInsert"/>
    <button type="submit" class="btn btn-success">Insert Employee</button>
	</form>
 
</div>
 
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>