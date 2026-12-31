<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.Date"%>
<%
/* 자바 코드를 .jsp 안에서 사용할 수 있음 */
Date date = new Date();
String serverTime = date.toString();

%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>스프링부트 끼얏호우</h1>
	<h1>jsp 안에서 scriptlet 구현한 현재 시간 : <%= serverTime %></h1>
</body>
</html>