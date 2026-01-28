<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Insertion</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container mt-5">
		<h2 class="text-center mb-4">Employee Insertion</h2>
 
		<form action="EmployeeController" method="post"
			class="border p-4 bg-light rounded">
			<input type="hidden" name="action" value="insert" />
 
			<!-- Employee ID -->
			<div class="mb-3">
				<label for="empid" class="form-label">Employee ID</label> <input
					type="text" class="form-control" id="empid" name="empid" required>
			</div>
 
			<!-- First Name -->
			<div class="mb-3">
				<label for="empfname" class="form-label">First Name</label> <input
					type="text" class="form-control" id="empfname" name="empfname"
					required>
			</div>
  
			<div class="mb-3">
				<label for="emplname" class="form-label">Last Name</label> <input
					type="text" class="form-control" id="emplname" name="emplname"
					required>
			</div>
 
			<div class="mb-3">
				<label for="empdob" class="form-label">Date of Birth</label> <input
					type="date" class="form-control" id="empdob"
					name="empdob" required>
			</div>
 

 
 
			<div class="mb-3">
				<label class="form-label">Qualifications</label>
				<c:forEach var="q" items="${qualifications}">
					<div class="form-check">
						<input class="form-check-input" type="checkbox" name="qual"
							value="${q.qid}" id="${q.qid}"> <label
							class="form-check-label" for="${q.qid}">${q.qname}</label>
					</div>
				</c:forEach>
			</div>
 
			
			<button type="submit" class="btn btn-primary w-100">Insert
				Employee</button>				
		</form>
		
	</div>
 
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
 