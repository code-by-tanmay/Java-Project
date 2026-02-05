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

import org.json.JSONArray;
import org.json.JSONObject;



/**
 * Servlet implementation class ViewLeaveStatus
 */
@WebServlet("/ViewLeaveStatus")
public class ViewLeaveStatus extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewLeaveStatus() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 response.setContentType("application/json");
	        response.setCharacterEncoding("UTF-8");

	        Connection con = ConnectionDB.getCon();
	        String contact_user = request.getParameter("contact");
	        PrintWriter out = response.getWriter();
	        ResultSet rs = null;
	        PreparedStatement pstmt = null;
	        JSONArray jsonArray = new JSONArray(); // Array to hold all towing station data

	        // Validate the contact parameter
	        if (contact_user == null || contact_user.trim().isEmpty()) {
	            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	            out.print("{\"error\": \"Contact parameter is missing\"}");
	            return;
	        }

	        try {
	            // Prepare query to fetch towing stations data
	            String query = "SELECT * FROM leave_tbl WHERE contact=?";
	            pstmt = con.prepareStatement(query);
	            pstmt.setString(1, contact_user);
	            
	            // Debug log to ensure the query is correct
	            System.out.println("Executing query: " + query + " with contact: " + contact_user);
	            
	            rs = pstmt.executeQuery();

	            // Loop through the result set and build the JSON object for each record
	            while (rs.next()) {
	                JSONObject jsonObject = new JSONObject();
	                jsonObject.put("id", rs.getInt("id"));
	                jsonObject.put("dateFrom", rs.getString("dateFrom"));
	                jsonObject.put("dateTo", rs.getString("dateTo"));
	                jsonObject.put("type", rs.getString("type"));
	                jsonObject.put("subType", rs.getString("subType"));
	                jsonObject.put("reason", rs.getString("reason"));
	                jsonObject.put("status", rs.getString("status"));

	                // Add the current record's data to the JSON array
	                jsonArray.put(jsonObject);
	            }

	            // Send the JSON response back to the client
	            out.print(jsonArray.toString());
	            out.flush();  // Ensure the response is written to the output stream

	        }catch (Exception e) {
	            e.printStackTrace();
	            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Return 500 status on error
	            out.print("{\"error\": \"Internal server error\"}");
	        } finally {
	            // Close ResultSet, PreparedStatement, and Connection if they are not null
	            try {
	                if (rs != null) rs.close();
	                if (pstmt != null) pstmt.close();
	               // if (con != null) con.close(); // Optionally close the connection if it's not managed in a pool
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	    }

	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        doGet(request, response);
	    }
	}