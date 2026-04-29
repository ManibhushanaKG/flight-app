package com.flight;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/sortPrice")
public class SortPriceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM flights ORDER BY price");

            PrintWriter out = res.getWriter();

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