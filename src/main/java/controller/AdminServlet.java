package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.*;

import dao.DBConnection;

public class AdminServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {

Connection con = DBConnection.getConnection();
Statement st = con.createStatement();

ResultSet rs = st.executeQuery(
"SELECT * FROM farmers WHERE role='farmer'");

List<Map<String,Object>> farmers = new ArrayList<>();

while(rs.next()){
Map<String,Object> row = new HashMap<>();
row.put("id", rs.getInt("farmer_id"));
row.put("name", rs.getString("name"));
row.put("phone", rs.getString("phone"));
row.put("land", rs.getDouble("land_size"));
farmers.add(row);
}

req.setAttribute("farmers", farmers);

RequestDispatcher rd = req.getRequestDispatcher("admin.jsp");
rd.forward(req,res);

} catch(Exception e){
e.printStackTrace();
}
}
}