<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<%
if(session.getAttribute("farmerId") == null){
    response.sendRedirect("index.jsp");
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
<link rel="stylesheet" href="css/dashboard.css?v=5">
</head>

<body>

<div class="sidebar">
<button onclick="show('soil')">Add Soil</button>
<button onclick="show('recommend')">Recommendation</button>
</div>

<div class="content">

<div>
<a href="dashboard.jsp">Home</a> |
<a href="logout">Logout</a>
</div>

<h2>Welcome <%=session.getAttribute("name")%></h2>
<p>Land: <%=session.getAttribute("land")%> acres</p>

<!-- SOIL -->
<div id="soil" class="section active">

<h3>Add Soil Data</h3>

<form action="soil" method="post">

<select name="crop" required>
<option value="">Select Crop</option>
<option value="rice">Rice</option>
<option value="wheat">Wheat</option>
<option value="maize">Maize</option>
<option value="sugarcane">Sugarcane</option>
<option value="bajra">Bajra</option>
</select>

<input name="nitrogen" placeholder="Nitrogen" required>
<input name="phosphorus" placeholder="Phosphorus" required>
<input name="potassium" placeholder="Potassium" required>
<input name="ph" placeholder="pH" required>

<button>Analyze</button>

</form>

</div>

<!-- RESULT -->
<div id="recommend" class="section">

<h3>Recommendation</h3>

<%
String result = (String) request.getAttribute("result");
String crop = (String) request.getAttribute("crop");

if(result != null){
%>

<div class="result-card">

<img src="images/<%=crop%>.jpg"
     onerror="this.src='images/default.jpg'">

<div class="result-text">

<h4>For <%=crop.toUpperCase()%> 🌾</h4>

<p><%= result.replace("\n","<br>") %></p>

<div class="tagline">
🌱 Follow these steps and watch your field turn green!
</div>

</div>

</div>

<%
}
%>

</div>

</div>

<script>
function show(id){
document.querySelectorAll(".section").forEach(s=>s.classList.remove("active"));
document.getElementById(id).classList.add("active");
}
</script>

<%
if(request.getAttribute("result") != null){
%>
<script>
window.onload=function(){show('recommend');}
</script>
<%
}
%>

</body>
</html>