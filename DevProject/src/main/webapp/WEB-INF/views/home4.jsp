<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>스프링부트 끼얏호우</h1>
	<table border = "1">
 		 <tr>
    		<td>map.userId</td>
    		<td>${map.userId}</td>
    		<td>${map["userId"]}</td>
    	</tr>
 		 <tr>
    		<td>map.userPw</td>
    		<td>${map.userPw}</td>
    		<td>${map["userPw"]}</td>
    	</tr>
 		 <tr>
    		<td>map.userEmail</td>
    		<td>${map.userEmail}</td>
    		<td>${map["userEmail"]}</td>
    	</tr>
 		 <tr>
    		<td>map.userName</td>
    		<td>${map.userName}</td>
    		<td>${map["userName"]}</td>
  		</tr>
	</table>

</body>
</html>