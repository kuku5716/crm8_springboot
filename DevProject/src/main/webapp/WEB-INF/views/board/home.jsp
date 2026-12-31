<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Board Home</h1>
	<form action ="/board/read/100" method = "get">
	<input type = "submit"  style = "font-size: 2rem" value="/board/read/100 get 방식">
	</form>
	
	<form action ="/board/read/1000" method = "post">
	<input type = "submit"  style = "font-size: 2rem" value="/board/read/1000 post 방식">
	</form>
	
	<form action ="/board/boardRead" method = "get">
	당신이 읽고자 하는 게시판 번호 : <input type = "text" name = "boardNo"> <br>
	<input type = "submit"  style = "font-size: 2rem" value="/board/boardRead get 방식">
	</form>
	
	<form action ="/board/boardRead" method = "post">
	당신이 읽고자 하는 게시판 번호 : <input type = "text" name = "boardNo"> <br>
	<input type = "submit"  style = "font-size: 2rem" value="/board/boardRead post 방식">
	</form>
	
	<form action ="/board/boardRead" method = "get">
	<input type = "submit" name = "boardNo" style = "font-size: 2rem" value="/board/boardRead get 방식">
	</form>
	
	<div>
		<a href = "/board/boardRead?boardNo">게시판 읽어오기(boardNo)</a> <br>
		<a href = "/board/boardRead?boardNo1">게시판 읽어오기(boardNo1)</a>
	</div>
</body>
</html>