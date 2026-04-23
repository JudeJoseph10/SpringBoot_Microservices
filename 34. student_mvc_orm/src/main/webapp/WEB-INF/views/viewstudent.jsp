<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>  
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>Student List</h1>
	<table border="2" width="70%" cellpadding="2">
	<tr><th>Roll</th><th>Name</th><th>City</th><th>Edit</th><th>Delete</th></tr>
    <c:forEach var="student" items="${list}"> 
    <tr>
    <td>${student.rollNumber}</td>
    <td>${student.name}</td>
    <td>${student.city}</td>
    <td><a href="editstudent/${student.rollNumber}">Edit</a></td>
    <td><a href="deletestuent/${student.rollNumber}">Delete</a></td>
    </tr>
    </c:forEach>
    </table>
    <br/>
    <a href="studentform">Add New Student Record</a>

</body>
</html>