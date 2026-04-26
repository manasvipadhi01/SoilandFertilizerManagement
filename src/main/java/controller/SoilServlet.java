package controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

import dao.DBConnection;

public class SoilServlet extends HttpServlet {

protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

try {

HttpSession session = req.getSession();
int farmerId = (int) session.getAttribute("farmerId");
double land = (double) session.getAttribute("land");

String crop = req.getParameter("crop");

double n = Double.parseDouble(req.getParameter("nitrogen"));
double p = Double.parseDouble(req.getParameter("phosphorus"));
double k = Double.parseDouble(req.getParameter("potassium"));
double ph = Double.parseDouble(req.getParameter("ph"));

Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"INSERT INTO soil_data(farmer_id,nitrogen,phosphorus,potassium,ph,crop_name) VALUES(?,?,?,?,?,?)");

ps.setInt(1, farmerId);
ps.setDouble(2, n);
ps.setDouble(3, p);
ps.setDouble(4, k);
ps.setDouble(5, ph);
ps.setString(6, crop);

ps.executeUpdate();

/* CALL ENGINE */
String result = util.RecommendationEngine.getResult(crop,n,p,k,ph,land);

req.setAttribute("result", result);
req.setAttribute("crop", crop);

RequestDispatcher rd = req.getRequestDispatcher("dashboard.jsp");
rd.forward(req,res);

} catch(Exception e){
e.printStackTrace();
}
}
}