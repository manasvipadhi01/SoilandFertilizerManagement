package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class AddFertilizerServlet extends HttpServlet {

protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"INSERT INTO fertilizers(fert_name,type,description) VALUES(?,?,?)");

ps.setString(1, req.getParameter("name"));
ps.setString(2, req.getParameter("type"));
ps.setString(3, req.getParameter("desc"));

ps.executeUpdate();

res.sendRedirect("admin.jsp?section=fert");

} catch(Exception e){
e.printStackTrace();
}
}
}