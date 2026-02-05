package com.guardianshield;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SuperAdmin
 */
@WebServlet("/SuperAdmin")
public class SuperAdmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SuperAdmin() {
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
	
		String email=request.getParameter("email");
		String pass=request.getParameter("password");
		PrintWriter pw=response.getWriter();
		
		
		if (email.equals("superadmin@gmail.com")&&pass.equals("superadmin"))
		{
			response.setContentType("text/html");
			pw.println("<script type=\"text/javascript\">");
			pw.println("alert('Login Successful');");
			pw.println("</script>");
			RequestDispatcher rd=request.getRequestDispatcher("SuperA_Dashboard.html");
			rd.include(request, response);
				}
		
		else
		{
			
			response.setContentType("text/html");
			pw.println("<script type=\"text/javascript\">");
			pw.println("alert('Wrong email or password');");
			pw.println("</script>");
			RequestDispatcher rd=request.getRequestDispatcher("Super_AdminLogin.html");
			rd.include(request, response);
			
			
		}
	}

	}


