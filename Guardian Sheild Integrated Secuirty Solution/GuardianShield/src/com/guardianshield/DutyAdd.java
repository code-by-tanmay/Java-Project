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
 * Servlet implementation class DutyAdd
 */
@WebServlet("/DutyAdd")
public class DutyAdd extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DutyAdd() {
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
		String to,email,from,date;
        PrintWriter pw=response.getWriter();
		
		to=request.getParameter("to");
		email=request.getParameter("email");
		from=request.getParameter("from");
		date=request.getParameter("date");

		
		
		//password=request.getParameter("password");

		try{
			Connection Con= ConnectionDB.getCon();
	PreparedStatement ps2= Con.prepareStatement("insert into extra_duty_tbl values(?,?,?,?,?)");
	
	ps2.setInt(1,0);
	ps2.setString(2,email);
	ps2.setString(3,date);
	ps2.setString(4,from);
	ps2.setString(5,to);

	int i=ps2.executeUpdate();
	if(i>0)
	{
		response.setContentType("text/html");
		pw.println("<script type=\"text/javascript\">");
		pw.println("alert('Added Successful');");
		pw.println("</script>");
		RequestDispatcher rd=request.getRequestDispatcher("addExtraDuty.jsp");
		rd.include(request, response);
		System.out.println("Welcome");
    
}
		else
		{
			response.setContentType("text/html");
			pw.println("<script type=\"text/javascript\">");
			pw.println("alert('Fail to Add Please Try Again');");
			pw.println("</script>");
			RequestDispatcher rd=request.getRequestDispatcher("addExtraDuty.jsp");
			rd.include(request,response);
			System.out.println("Fail");
			
			
		}
		
	}
catch(Exception e){
e.printStackTrace();

	}

	}

}

