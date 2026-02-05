package com.guardianshield;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.json.JSONObject;

/**
 * Servlet implementation class Userlogin
 */
@WebServlet("/Userlogin")
public class Userlogin extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Userlogin() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String mobile = request.getParameter("key_mobile");
        String pwd = request.getParameter("key_pass");

        // Set response type to JSON
        response.setContentType("application/json");
        PrintWriter pw = response.getWriter();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // Establish connection to the database
            con = ConnectionDB.getCon();

            if (con == null) {
                throw new Exception("Database connection failed");
            }

            // Prepare SQL query
            ps = con.prepareStatement("SELECT contact FROM staff WHERE contact = ? AND password = ?");
            ps.setString(1, mobile);
            ps.setString(2, pwd);

            rs = ps.executeQuery();

            JSONObject jsonResponse = new JSONObject();

            if (rs.next()) {
                // Fetch user contact and include it in the response
                String userContact = rs.getString("contact");

                jsonResponse.put("success", true);
                jsonResponse.put("message", "Login Successful");
                jsonResponse.put("contact", userContact); // Include contact in response
            } else {
                jsonResponse.put("success", false);
                jsonResponse.put("message", "Wrong User Credentials");
            }

            pw.println(jsonResponse.toString());

        } catch (Exception e) {
            e.printStackTrace();
            JSONObject jsonResponse = new JSONObject();
            try {
                jsonResponse.put("success", false);
                jsonResponse.put("message", "Error: " + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            pw.println(jsonResponse.toString());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        pw.close();
    }
}
