<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>  
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>Edit Student</h1>
       <form:form method="POST" action="/student_mvc_orm/editsave">  
      	<table >  
      	<tr>
      	<td></td>  
         <td><form:hidden  path="rollNumber" /></td>
         </tr> 
         <tr>  
          <td>Enter Name : </td> 
          <td><form:input path="name"  /></td>
         </tr>  
         <tr>  
          <td>Enter City :</td>  
          <td><form:input path="city" /></td>
         </tr> 
        
         
         <tr>  
          <td> </td>  
          <td><input type="submit" value="Edit Save" /></td>  
         </tr>  
        </table>  
       </form:form>  

</body>
</html>