package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class DeleteFertilizerServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {

int id = Integer.parseInt(req.getParameter("id"));

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"DELETE FROM fertilizers WHERE fert_id=?");

ps.setInt(1, id);
ps.executeUpdate();

res.sendRedirect("admin.jsp?section=fert");

} catch(Exception e){
e.printStackTrace();
}
}
}