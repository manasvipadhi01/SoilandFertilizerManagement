package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import dao.DBConnection;

public class UpdateCropServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    try {
        int id = Integer.parseInt(req.getParameter("id"));

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM crops WHERE crop_id=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            req.setAttribute("editCrop", rs);
            RequestDispatcher rd = req.getRequestDispatcher("admin.jsp?section=crop");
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
        double n = Double.parseDouble(req.getParameter("n"));
        double p = Double.parseDouble(req.getParameter("p"));
        double k = Double.parseDouble(req.getParameter("k"));
        double phmin = Double.parseDouble(req.getParameter("phmin"));
        double phmax = Double.parseDouble(req.getParameter("phmax"));

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
        "UPDATE crops SET crop_name=?, ideal_n=?, ideal_p=?, ideal_k=?, ideal_ph_min=?, ideal_ph_max=? WHERE crop_id=?");

        ps.setString(1, name);
        ps.setDouble(2, n);
        ps.setDouble(3, p);
        ps.setDouble(4, k);
        ps.setDouble(5, phmin);
        ps.setDouble(6, phmax);
        ps.setInt(7, id);

        ps.executeUpdate();

        res.sendRedirect("admin.jsp?section=crop");

    } catch(Exception e){
        e.printStackTrace();
    }
}
}