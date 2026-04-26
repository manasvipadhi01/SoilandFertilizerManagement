package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class RegisterServlet extends HttpServlet {

protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {

String name = req.getParameter("name");
String phone = req.getParameter("phone");
String address = req.getParameter("address");
String password = req.getParameter("password");

/* VALIDATION */
if(!phone.matches("\\d{10}")){
    res.sendRedirect("index.jsp?error=phone");
    return;
}

if(!password.matches("[A-Za-z0-9]{6,15}")){
    res.sendRedirect("index.jsp?error=pass");
    return;
}

double land = Double.parseDouble(req.getParameter("land"));

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"INSERT INTO farmers(name,phone,address,land_size,password,role) VALUES(?,?,?,?,?,?)");

ps.setString(1, name);
ps.setString(2, phone);
ps.setString(3, address);
ps.setDouble(4, land);
ps.setString(5, password);
ps.setString(6, "farmer");

ps.executeUpdate();

res.sendRedirect("index.jsp?registered=1");

} catch(Exception e){
e.printStackTrace();
res.sendRedirect("index.jsp?error=invalid");
}
}
}