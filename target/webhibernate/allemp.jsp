<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%@ page isELIgnored = "false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee details</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" 
      rel="stylesheet" 
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" 
      crossorigin="anonymous">
</head>
<body>
<div class="container-fluid bg-dark text-white text-center p-3">
	<h1>List of employees</h1>
	<c:out value="${msg}"/>
	<table class='table table-bordered'>
	<tr>
		<th>Emp id</th>
		<th>First name</th>
		<th>Last name</th>
		<th>DOB</th>
		<th>Qualification</th>
	</tr>
	${list} 
	<c:forEach var ="l2" items ="${list}" >
	
	 <tr>
                <td>${l2.getEmpid()}</td>
                <td>${l2.getEmpfname()}</td>
                <td>${l2.getEmplname()}</td>
                <td>${l2.getEmpdob()}</td>
                <td><c:forEach var ="l3" items ="${l2. getQual()}">
                ${l3.getQname()}, 
                </c:forEach>
                </td>
            </tr>
	</c:forEach>
	</table>
	<a href="index.jsp">Back</a>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" 
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" 
        crossorigin="anonymous"></script>
</body>
</html>