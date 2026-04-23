<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2> Please enter Roll and Name to see Result</h2>


<form action="/mvc_result/result" method="post">
			Roll No. <input type="text" name="roll" /> <br>
			Student Name. <input type="text" name="name" />  <br>
			
			<input type="submit" value="Get Result" /><br>
</form>


</body>
</html>