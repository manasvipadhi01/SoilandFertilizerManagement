package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class UpdateFertilizerServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    try {
        int id = Integer.parseInt(req.getParameter("id"));

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM fertilizers WHERE fert_id=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            req.setAttribute("editFert", rs);
            RequestDispatcher rd = req.getRequestDispatcher("admin.jsp?section=fert");
            rd.forward(req, res);
        }

    } catch(Exception e){
        e.printStackTrace();
    }
}

protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    try {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String type = req.getParameter("type");
        String desc = req.getParameter("desc");

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
        "UPDATE fertilizers SET fert_name=?, type=?, description=? WHERE fert_id=?");

        ps.setString(1, name);
        ps.setString(2, type);
        ps.setString(3, desc);
        ps.setInt(4, id);

        ps.executeUpdate();

        res.sendRedirect("admin.jsp?section=fert");

    } catch(Exception e){
        e.printStackTrace();
    }
}
}