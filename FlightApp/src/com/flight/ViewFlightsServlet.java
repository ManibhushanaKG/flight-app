package com.flight;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/view")
public class ViewFlightsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM flights");

            PrintWriter out = res.getWriter();
            out.println("<h2>Flights</h2>");

            while (rs.next()) {
                out.println(
                    rs.getString(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | ₹" +
                    rs.getDouble(4) + "<br>"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}