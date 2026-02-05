package com.guardianshield;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MarkAttendance
 */
@WebServlet("/MarkAttendance")
public class MarkAttendance extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MarkAttendance() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieve data from the request
        String empid = request.getParameter("userContact");
        String label = request.getParameter("label");
        String qrLatitude = request.getParameter("qr_latitude");
        String qrLongitude = request.getParameter("qr_longitude");
        String scanLatitude = request.getParameter("scan_latitude");
        String scanLongitude = request.getParameter("scan_longitude");
        String dateTime = request.getParameter("dateTime");
        String distance = request.getParameter("distance");

        //Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // Establish database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = ConnectionDB.getCon();

            // SQL query to insert attendance record
            String sql = "INSERT INTO attendance (empid, label, qr_latitude, qr_longitude, scan_latitude, scan_longitude, dateTime, distance) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);

            // Set parameters
            pstmt.setString(1, empid);
            pstmt.setString(2, label);
            pstmt.setString(3, qrLatitude);
            pstmt.setString(4, qrLongitude);
            pstmt.setString(5, scanLatitude);
            pstmt.setString(6, scanLongitude);
            pstmt.setString(7, dateTime);
            pstmt.setString(8, distance);

            // Execute the query
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                //out.println("Attendance marked successfully!");
            	System.out.println("Attendance marked successfully");
            } else {
                //out.println("Failed to mark attendance.");
            	System.out.println("Failed to mark attendance");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            //out.println("Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                //if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

