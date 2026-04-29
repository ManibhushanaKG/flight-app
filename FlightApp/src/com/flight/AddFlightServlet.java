package com.flight;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/add")
public class AddFlightServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try {
            String fn = req.getParameter("fno");
            String d = req.getParameter("dest");
            String t = req.getParameter("time");
            double p = Double.parseDouble(req.getParameter("price"));

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO flights (flight_number, destination, departure_time, price) VALUES (?, ?, ?, ?)");

            ps.setString(1, fn);
            ps.setString(2, d);
            ps.setString(3, t);
            ps.setDouble(4, p);

            ps.executeUpdate();

            res.getWriter().println("Flight Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}