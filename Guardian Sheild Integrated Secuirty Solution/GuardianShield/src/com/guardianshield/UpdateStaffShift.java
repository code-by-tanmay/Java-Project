package com.guardianshield;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UpdateStaffShift
 */
@WebServlet("/UpdateStaffShift")
public class UpdateStaffShift extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateStaffShift() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		PrintWriter pw=response.getWriter();
        int id = Integer.parseInt(request.getParameter("id"));
        String intime = request.getParameter("intime");
        String outtime = request.getParameter("outtime");
        String shift = request.getParameter("shift");
        String day1 = request.getParameter("day1");
        String day2 = request.getParameter("day2");
        String email = request.getParameter("email");
        String leave = request.getParameter("leave");
        // Retrieve other parameters as needed

        
        PreparedStatement ps = null;

        try {
			Connection con = ConnectionDB.getCon();
            ps = con.prepareStatement("UPDATE shift_timetable_tbl SET intime = ?, outtime = ?, shift = ?, day1 = ?,day2 = ?, staff_email =?, leaveDay =?  WHERE id = ?");
            ps.setString(1, intime);
            ps.setString(2, outtime);
            ps.setString(3, shift);
            ps.setString(4, day1);
            ps.setString(5, day2);
            ps.setString(6, email);
            ps.setString(7, leave);
            ps.setInt(8, id);
            int r= ps.executeUpdate();
            if(r>0)
			{

 				response.setContentType("text/html");
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Shifts Updated Successfully');");
				pw.println("</script>");
				RequestDispatcher rd=request.getRequestDispatcher("viewAssignedShift.jsp");
				rd.include(request, response);          
				
			}else{
   
            response.setContentType("text/html");
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Failed to Update ');");
				pw.println("</script>");
				RequestDispatcher rd=request.getRequestDispatcher("viewAssignedShift.jsp");
				rd.include(request, response);  
				}
    
        } catch (Exception e) {
            e.printStackTrace();
        }
	}


}
