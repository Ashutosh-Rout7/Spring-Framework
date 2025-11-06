<%@ page import="in.sp.beans.User" %>
<%
User us = (User) session.getAttribute("session_user");

if (us == null) 
{
    response.sendRedirect("login.html"); // ✅ redirect to login if session is null
    return;
}

String name = us.getName();
String email = us.getEmail();
String city = us.getCity();
String password =us.getPassword();
String college =us.getCollege();
String section =us.getSection();

%>
<html>
<body style="background-color: lime;">
<h3>WELCOME : <%= name %></h3>
<h3>EMAIL : <%= email %></h3>
<h3>CITY : <%= city %></h3>
<h3>PASSWORD: <%= password %></h3>
<h3>COLLEGE : <%= college %></h3>
<h3>SECTION : <%= section %></h3>

<a href="logout">LOGOUT</a>
</body>
</html>
