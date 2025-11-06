<%@page import="in.sp.beans.user" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Info</title>
</head>
<body style="background-color: lime;">

<%
user us=(user)session.getAttribute("session_user");
String name=us.getName();
String email=us.getEmail();
String city=us.getCity();

%>
<h3>WELCOME :<%=name %></h3>
<h3>EMAIL :<%=email %></h3>
<h3>CITY :<%=city%></h3>

<a href="logout">LOGOUT</a>
</body>
</html>
