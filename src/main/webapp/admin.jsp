<%@ page import="java.sql.*" %>
<%@ page import="dao.DBConnection" %>

<%
if(session.getAttribute("farmerId")==null){
    response.sendRedirect("index.jsp");
}

String role=(String)session.getAttribute("role");
if(role==null || !role.equals("admin")){
    response.sendRedirect("dashboard.jsp");
}

Connection con=DBConnection.getConnection();

/* REPORT */
ResultSet r1 = con.createStatement().executeQuery("SELECT COUNT(*) FROM farmers WHERE role='farmer'");
r1.next(); int totalFarmers = r1.getInt(1);

ResultSet r2 = con.createStatement().executeQuery("SELECT COUNT(*) FROM soil_data");
r2.next(); int totalSoil = r2.getInt(1);

ResultSet r3 = con.createStatement().executeQuery("SELECT COUNT(*) FROM crops");
r3.next(); int totalCrops = r3.getInt(1);

ResultSet r4 = con.createStatement().executeQuery("SELECT COUNT(*) FROM fertilizers");
r4.next(); int totalFert = r4.getInt(1);

/* SEARCH */
String keyword=request.getParameter("keyword");
PreparedStatement psFarmers;

if(keyword!=null && !keyword.trim().equals("")){
    psFarmers=con.prepareStatement("SELECT * FROM farmers WHERE role='farmer' AND name ILIKE ?");
    psFarmers.setString(1,"%"+keyword+"%");
}else{
    psFarmers=con.prepareStatement("SELECT * FROM farmers WHERE role='farmer'");
}

ResultSet rsFarmers=psFarmers.executeQuery();

/* DATA */
ResultSet rsSoil=con.createStatement().executeQuery("SELECT * FROM soil_data");
ResultSet rsCrop=con.createStatement().executeQuery("SELECT * FROM crops");
ResultSet rsFert=con.createStatement().executeQuery("SELECT * FROM fertilizers");

/* EDIT DATA */
ResultSet editFarmer = (ResultSet)request.getAttribute("editFarmer");
ResultSet editCrop = (ResultSet)request.getAttribute("editCrop");
ResultSet editFert = (ResultSet)request.getAttribute("editFert");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Panel</title>
<link rel="stylesheet" href="css/dashboard.css?v=50">

<style>
.edit-btn{
    background:#1976d2;
    color:white;
    padding:6px 10px;
    border-radius:6px;
    text-decoration:none;
}
.delete-btn{
    background:#e53935;
    color:white;
    padding:6px 10px;
    border-radius:6px;
    text-decoration:none;
}
</style>
</head>

<body>

<div class="sidebar">
<h3>Admin Panel</h3>
<button onclick="show('report')">Dashboard</button>
<button onclick="show('farmers')">Farmers</button>
<button onclick="show('soil')">Soil</button>
<button onclick="show('crop')">Crops</button>
<button onclick="show('fert')">Fertilizers</button>
</div>

<div class="content">

<div class="topbar">
<a href="logout">Logout</a>
</div>

<!-- ================= REPORT ================= -->
<div id="report" class="section active">
<h2>System Overview</h2>

<div class="card-grid">
<div class="card"><h3>Total Farmers</h3><p><%= totalFarmers %></p></div>
<div class="card"><h3>Soil Records</h3><p><%= totalSoil %></p></div>
<div class="card"><h3>Crops</h3><p><%= totalCrops %></p></div>
<div class="card"><h3>Fertilizers</h3><p><%= totalFert %></p></div>
</div>
</div>

<!-- ================= FARMERS ================= -->
<div id="farmers" class="section">
<h2>Farmers</h2>

<% if(editFarmer != null){ %>
<form action="updateFarmer" method="post" class="card">
<input type="hidden" name="id" value="<%=editFarmer.getInt("farmer_id")%>">
<input name="name" value="<%=editFarmer.getString("name")%>">
<input name="phone" value="<%=editFarmer.getString("phone")%>">
<input name="address" value="<%=editFarmer.getString("address")%>">
<input name="land" value="<%=editFarmer.getDouble("land_size")%>">
<button class="edit-btn">Update Farmer</button>
</form>
<% } %>

<form method="get">
<input type="hidden" name="section" value="farmers">
<input name="keyword" placeholder="Search farmer">
<button type="submit">Search</button>
</form>

<table>
<tr>
<th>ID</th><th>Name</th><th>Phone</th><th>Address</th><th>Land</th><th>Action</th>
</tr>

<%
while(rsFarmers.next()){
int id = rsFarmers.getInt("farmer_id");
%>
<tr>
<td><%=id%></td>
<td><%=rsFarmers.getString("name")%></td>
<td><%=rsFarmers.getString("phone")%></td>
<td><%=rsFarmers.getString("address")%></td>
<td><%=rsFarmers.getDouble("land_size")%></td>
<td>
<a class="edit-btn" href="updateFarmer?id=<%=id%>&section=farmers">Edit</a>
<a class="delete-btn" href="deleteFarmer?id=<%=id%>&section=farmers">Delete</a>
</td>
</tr>
<% } %>

</table>
</div>

<!-- ================= SOIL ================= -->
<div id="soil" class="section">
<h2>Soil Records</h2>

<table>
<tr><th>ID</th><th>N</th><th>P</th><th>K</th><th>pH</th><th>Action</th></tr>

<%
while(rsSoil.next()){
int id = rsSoil.getInt("soil_id");
%>
<tr>
<td><%=id%></td>
<td><%=rsSoil.getDouble("nitrogen")%></td>
<td><%=rsSoil.getDouble("phosphorus")%></td>
<td><%=rsSoil.getDouble("potassium")%></td>
<td><%=rsSoil.getDouble("ph")%></td>
<td>
<a class="delete-btn" href="deleteSoil?id=<%=id%>&section=soil">Delete</a>
</td>
</tr>
<% } %>

</table>
</div>

<!-- ================= CROPS ================= -->
<div id="crop" class="section">

<h2>Add Crop</h2>

<% if(editCrop != null){ %>
<form action="updateCrop" method="post" class="card">
<input type="hidden" name="id" value="<%=editCrop.getInt("crop_id")%>">
<input name="name" value="<%=editCrop.getString("crop_name")%>">
<input name="n" value="<%=editCrop.getDouble("ideal_n")%>">
<input name="p" value="<%=editCrop.getDouble("ideal_p")%>">
<input name="k" value="<%=editCrop.getDouble("ideal_k")%>">
<input name="phmin" value="<%=editCrop.getDouble("ideal_ph_min")%>">
<input name="phmax" value="<%=editCrop.getDouble("ideal_ph_max")%>">
<button class="edit-btn">Update Crop</button>
</form>
<% } %>

<form action="addCrop?section=crop" method="post">
<input name="name" placeholder="Crop Name" required>
<input name="n" placeholder="N" required>
<input name="p" placeholder="P" required>
<input name="k" placeholder="K" required>
<input name="phmin" placeholder="pH min" required>
<input name="phmax" placeholder="pH max" required>
<button>Add Crop</button>
</form>

<h2>Available Crops</h2>

<div class="card-grid">
<%
while(rsCrop.next()){
String cropName = rsCrop.getString("crop_name").toLowerCase().replace(" ","");
int id = rsCrop.getInt("crop_id");
%>

<div class="card">
<img src="images/<%=cropName%>.jpg" onerror="this.src='images/default.jpg'">

<div class="card-body">
<h4><%=rsCrop.getString("crop_name")%></h4>

<div class="badge-row">
<span>N: <%=rsCrop.getDouble("ideal_n")%></span>
<span>P: <%=rsCrop.getDouble("ideal_p")%></span>
<span>K: <%=rsCrop.getDouble("ideal_k")%></span>
</div>

</div>

<div class="card-actions">
<a class="edit-btn" href="updateCrop?id=<%=id%>&section=crop">Edit</a>
<a class="delete-btn" href="deleteCrop?id=<%=id%>&section=crop">Delete</a>
</div>

</div>
<% } %>
</div>
</div>

<!-- ================= FERTILIZER ================= -->
<div id="fert" class="section">

<h2>Add Fertilizer</h2>

<% if(editFert != null){ %>
<form action="updateFertilizer" method="post" class="card">
<input type="hidden" name="id" value="<%=editFert.getInt("fert_id")%>">
<input name="name" value="<%=editFert.getString("fert_name")%>">
<input name="type" value="<%=editFert.getString("type")%>">
<input name="desc" value="<%=editFert.getString("description")%>">
<button class="edit-btn">Update Fertilizer</button>
</form>
<% } %>

<form action="addFertilizer?section=fert" method="post">
<input name="name" placeholder="Name" required>
<input name="type" placeholder="Type" required>
<input name="desc" placeholder="Description" required>
<button>Add</button>
</form>

<h2>Available Fertilizers</h2>

<div class="card-grid">
<%
while(rsFert.next()){
int id = rsFert.getInt("fert_id");
%>

<div class="card">
<img src="images/fertilizer.jpg">

<div class="card-body">
<h4><%=rsFert.getString("fert_name")%></h4>
<p><%=rsFert.getString("type")%></p>
</div>

<div class="card-actions">
<a class="edit-btn" href="updateFertilizer?id=<%=id%>&section=fert">Edit</a>
<a class="delete-btn" href="deleteFertilizer?id=<%=id%>&section=fert">Delete</a>
</div>

</div>

<% } %>
</div>

</div>

</div>

<script>
function show(id){
document.querySelectorAll(".section").forEach(s=>s.classList.remove("active"));
document.getElementById(id).classList.add("active");
}

window.onload = function(){
const sec = new URLSearchParams(window.location.search).get("section");
if(sec){ show(sec); }
};
</script>

</body>
</html>