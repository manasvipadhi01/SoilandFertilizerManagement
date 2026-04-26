<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="css/style.css?v=3">
<meta charset="UTF-8">
<title>Soil System</title>
</head>
<body>

<div class="overlay">
<div class="card">

<h2>Soil System</h2>

<%
String err = request.getParameter("error");

if(request.getParameter("registered") != null){
%>
<p style="color:black;">Registration Successful! Please Login</p>
<%
}

if("phone".equals(err)){
%>
<p style="color:red;">Phone must be 10 digits</p>
<%
}

if("pass".equals(err)){
%>
<p style="color:red;">Password must be 6-15 alphanumeric</p>
<%
}

if("invalid".equals(err)){
%>
<p style="color:red;">Invalid Login</p>
<%
}
%>

<!-- LOGIN -->
<div id="loginBox">

<form action="login" method="post">

<input name="phone" placeholder="Phone Number"
pattern="[0-9]{10}" title="Enter 10 digit phone number" required>

<input type="password" name="password" placeholder="Password"
pattern="[A-Za-z0-9]{6,15}"
title="6-15 characters (letters & numbers only)" required>

<div style="margin-top:15px;">
<button type="submit" style="margin-bottom:10px;">Login</button>

<button type="button" onclick="showRegister()" 
style="background:#fff; color:#2e7d32; border:1px solid #2e7d32;">
New User? Register
</button>
</div>

</form>

</div>

<!-- REGISTER -->
<div id="registerBox" style="display:none;">

<form action="register" method="post">

<input name="name" placeholder="Name" required>

<input name="phone" placeholder="Phone Number"
pattern="[0-9]{10}" title="Enter 10 digit phone number" required>

<input name="address" placeholder="Address" required>

<input name="land" placeholder="Land (acres)" required>

<input type="password" name="password" placeholder="Password"
pattern="[A-Za-z0-9]{6,15}"
title="6-15 characters (letters & numbers only)" required>

<div style="margin-top:15px;">
<button type="submit" style="margin-bottom:10px;">Register</button>

<button type="button" onclick="showLogin()" 
style="background:#fff; color:#2e7d32; border:1px solid #2e7d32;">
Back to Login
</button>
</div>

</form>

</div>

</div>
</div>

<script>
function showRegister(){
document.getElementById("loginBox").style.display="none";
document.getElementById("registerBox").style.display="block";
}

function showLogin(){
document.getElementById("loginBox").style.display="block";
document.getElementById("registerBox").style.display="none";
}
</script>

</body>
</html>