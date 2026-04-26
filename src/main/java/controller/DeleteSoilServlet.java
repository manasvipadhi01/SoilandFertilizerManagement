package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class DeleteSoilServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {

int id = Integer.parseInt(req.getParameter("id"));

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"DELETE FROM soil_data WHERE soil_id=?");

ps.setInt(1, id);
ps.executeUpdate();

res.sendRedirect("admin.jsp?section=soil");

} catch(Exception e){
e.printStackTrace();
}
}
}