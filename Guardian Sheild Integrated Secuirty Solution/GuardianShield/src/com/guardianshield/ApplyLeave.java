package com.guardianshield;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ApplyLeave
 */
@WebServlet("/ApplyLeave")
public class ApplyLeave extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ApplyLeave() {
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
		doGet(request, response);
		 String dateFrom, dateTo, typeOfLeave, subTypeOfLeave, reason, status;
	        PrintWriter pw = response.getWriter();

	        // Get form parameters
	        //title = request.getParameter("leave_title");
	        dateFrom = request.getParameter("date_from");
	        dateTo = request.getParameter("date_to");
	        typeOfLeave = request.getParameter("type_of_leave");
	        subTypeOfLeave = request.getParameter("sub_type_of_leave");
	        reason = request.getParameter("reason");
	       String contact = request.getParameter("contact");
	       System.out.println("Contact:"+contact);
	        status = "Pending"; // Default status

	        try {
	            // Establish a database connection
	            Connection con = ConnectionDB.getCon();
	            PreparedStatement ps = con.prepareStatement("INSERT INTO leave_tbl VALUES (?, ?, ?, ?, ?, ?, ?, ?)");

	            // Set the values for the SQL query
	            ps.setInt(1, 0);
	            ps.setString(2, dateFrom);
	            ps.setString(3, dateTo);
	            ps.setString(4, typeOfLeave);
	            ps.setString(5, subTypeOfLeave);
	            ps.setString(6, reason);
	            ps.setString(7, status);
	            ps.setString(8, contact);
	            // Execute the query
	            int i = ps.executeUpdate();

	            if (i > 0) {
	                response.setContentType("text/html");
	                pw.println("<script type=\"text/javascript\">");
	                pw.println("alert('Leave Applied Successfully');");
	                pw.println("</script>");
	                System.out.println("Leave applied successfully.");
	            } else {
	                response.setContentType("text/html");
	                pw.println("<script type=\"text/javascript\">");
	                pw.println("alert('Failed to Apply Leave. Please Try Again.');");
	                pw.println("</script>");
	                System.out.println("Failed to apply leave.");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.setContentType("text/html");
	            pw.println("<script type=\"text/javascript\">");
	            pw.println("alert('Error occurred while applying leave. Please contact support.');");
	            pw.println("</script>");
	        }
	    }
	}