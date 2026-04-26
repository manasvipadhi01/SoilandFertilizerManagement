package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class AddCropServlet extends HttpServlet {
protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"INSERT INTO crops VALUES(DEFAULT,?,?,?,?,?,?)");

ps.setString(1, req.getParameter("name"));
ps.setDouble(2, Double.parseDouble(req.getParameter("n")));
ps.setDouble(3, Double.parseDouble(req.getParameter("p")));
ps.setDouble(4, Double.parseDouble(req.getParameter("k")));
ps.setDouble(5, Double.parseDouble(req.getParameter("phmin")));
ps.setDouble(6, Double.parseDouble(req.getParameter("phmax")));

ps.executeUpdate();
res.sendRedirect("admin.jsp?section=crop");
} catch(Exception e){ e.printStackTrace(); }
}
}