package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class LoginServlet extends HttpServlet {

protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

String phone = req.getParameter("phone");
String password = req.getParameter("password");

/* VALIDATION */
if(!phone.matches("\\d{10}") || 
   !password.matches("[A-Za-z0-9]{6,15}")){
    res.sendRedirect("index.jsp?error=invalid");
    return;
}

try {

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"SELECT * FROM farmers WHERE phone=? AND password=?");

ps.setString(1, phone);
ps.setString(2, password);

ResultSet rs = ps.executeQuery();

if(rs.next()) {

HttpSession session = req.getSession();
session.setAttribute("farmerId", rs.getInt("farmer_id"));
session.setAttribute("name", rs.getString("name"));
session.setAttribute("land", rs.getDouble("land_size"));
session.setAttribute("role", rs.getString("role"));

if("admin".equalsIgnoreCase(rs.getString("role")))
    res.sendRedirect("admin.jsp");
else
    res.sendRedirect("dashboard.jsp");

} else {
res.sendRedirect("index.jsp?error=invalid");
}

} catch(Exception e){
e.printStackTrace();
res.sendRedirect("index.jsp?error=invalid");
}
}
}