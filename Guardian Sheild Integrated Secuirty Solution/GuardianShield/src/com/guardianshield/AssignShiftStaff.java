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
 * Servlet implementation class AssignShiftStaff
 */
@WebServlet("/AssignShiftStaff")
public class AssignShiftStaff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AssignShiftStaff() {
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
        //int id = Integer.parseInt(request.getParameter("id"));
        String id = request.getParameter("email");
        String intime = request.getParameter("intime");
        String outtime = request.getParameter("outtime");
        String shift = request.getParameter("shift");
        String day1 = request.getParameter("day1");
        String day2 = request.getParameter("day2");
        String leaveDay = request.getParameter("week");
        // Retrieve other parameters as needed

        
        PreparedStatement ps = null;

        try {
			Connection con = ConnectionDB.getCon();
            ps = con.prepareStatement("insert into shift_timetable_tbl values(?,?,?,?,?,?,?,?)");
            ps.setInt(1,0);
            ps.setString(2, intime);
            ps.setString(3, outtime);
            ps.setString(4, shift);
            ps.setString(5, day1);
            ps.setString(6, day2);
            ps.setString(7, id);
            ps.setString(8, leaveDay);
            int r= ps.executeUpdate();
            if(r>0)
			{

 				response.setContentType("text/html");
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Shifts Assigned Successfully');");
				pw.println("</script>");
				RequestDispatcher rd=request.getRequestDispatcher("viewShiftSadmin.jsp");
				rd.include(request, response);          
				
			}else{
   
            response.setContentType("text/html");
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Failed to Update ');");
				pw.println("</script>");
				RequestDispatcher rd=request.getRequestDispatcher("viewShiftSadmin.jsp");
				rd.include(request, response);  
				}
    
        } catch (Exception e) {
            e.printStackTrace();
        }
	}


}

