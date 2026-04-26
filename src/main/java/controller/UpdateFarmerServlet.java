package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class UpdateFarmerServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    try {
        int id = Integer.parseInt(req.getParameter("id"));

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM farmers WHERE farmer_id=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            req.setAttribute("editFarmer", rs);
            RequestDispatcher rd = req.getRequestDispatcher("admin.jsp?section=farmers");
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
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");
        double land = Double.parseDouble(req.getParameter("land"));

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
        "UPDATE farmers SET name=?, phone=?, address=?, land_size=? WHERE farmer_id=?");

        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, address);
        ps.setDouble(4, land);
        ps.setInt(5, id);

        ps.executeUpdate();

        res.sendRedirect("admin.jsp?section=farmers");

    } catch(Exception e){
        e.printStackTrace();
    }
}
}