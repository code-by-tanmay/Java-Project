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
 * Servlet implementation class UpdateStaffDetails
 */
@WebServlet("/UpdateStaffDetails")
public class UpdateStaffDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateStaffDetails() {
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
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String contact = request.getParameter("contact");
     
        // Retrieve other parameters as needed

        
        PreparedStatement ps = null;

        try {
			Connection con = ConnectionDB.getCon();
            ps = con.prepareStatement("UPDATE staff SET name = ?, email = ?, contact = ? WHERE id = ?");
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, contact);
            ps.setString(4, id);
            int r= ps.executeUpdate();
            if(r>0)
			{

 				response.setContentType("text/html");
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Profile Updated Successfully');");
				pw.println("</script>");
				RequestDispatcher rd=request.getRequestDispatcher("ViewStaff_Superadmin.jsp");
				rd.include(request, response);          
				
			}else{
   
            response.setContentType("text/html");
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Failed to Update ');");
				pw.println("</script>");
				RequestDispatcher rd=request.getRequestDispatcher("ViewStaff_Superadmin.jsp");
				rd.include(request, response);  
				}
    
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}