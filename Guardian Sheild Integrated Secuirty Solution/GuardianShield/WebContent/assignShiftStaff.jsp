<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="com.guardianshield.*" %>
<%@page import="java.util.*" %>
<%@page import="java.sql.*"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
  <meta charset="utf-8">
  <meta content="width=device-width, initial-scale=1.0" name="viewport">
  <title>Guardian Shield</title>
  <meta name="description" content="">
  <meta name="keywords" content="">

  <!-- Favicons -->
  <link href="assets/img/security.png" rel="icon">
  <link href="assets/img/apple-touch-icon.png" rel="apple-touch-icon">

  <!-- Fonts -->
  <link href="https://fonts.googleapis.com" rel="preconnect">
  <link href="https://fonts.gstatic.com" rel="preconnect" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Open+Sans:wght@300;400;500;600;700&display=swap" rel="stylesheet">

  <!-- Vendor CSS Files -->
  <link href="assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
  <link href="assets/vendor/bootstrap-icons/bootstrap-icons.css" rel="stylesheet">
  <link href="assets/vendor/aos/aos.css" rel="stylesheet">
  <link href="assets/vendor/glightbox/css/glightbox.min.css" rel="stylesheet">
  <link href="assets/vendor/swiper/swiper-bundle.min.css" rel="stylesheet">

  <!-- Main CSS File -->
  <link href="assets/css/main.css" rel="stylesheet">

  <style>
    body, html {
      height: 100%;
    }

    .contact-form-container {
      background: rgba(255, 255, 255, 0.9); /* Semi-transparent white */
      padding: 20px;
      border-radius: 10px;
      box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
    }

    .main {
      display: flex;
      align-items: center;
      justify-content: center;
      height: 100vh; /* Full height of the viewport */
    }

    /* Additional styling for the buttons */
    button[type="submit"] {
      background-color: #007bff; /* Bootstrap primary color */
      color: white;
      border: none;
      padding: 10px 20px;
      border-radius: 5px;
      cursor: pointer;
    }

    button[type="submit"]:hover {
      background-color: #0056b3; /* Darker shade for hover effect */
    }
  </style>

</head>

<body class="contact-page" style="background-image:url(assets/img/se1.jpg);background-size:cover;background-repeat:no-repeat;">

  <header id="header" class="header d-flex align-items-center sticky-top">
    <div class="container-fluid container-xl position-relative d-flex align-items-center">

      <a href="index.html" class="logo d-flex align-items-center me-auto">
        <!-- Uncomment the line below if you also wish to use an image logo -->
        <!-- <img src="assets/img/logo.png" alt=""> -->
        <h1 class="sitename">Super Admin Dashboard</h1>
      </a>

      <nav id="navmenu" class="navmenu">
        <ul>
          <li><a href="SuperA_Dashboard.html" class="btn-getstarted">Home<br></a></li>
          <li><a href="AddStaff.html" class="btn-getstarted">Add Staff</a></li>
        <!--    <li><a href="#" class="btn-getstarted">Approve/Disapprove Staff</a></li> -->
          <li><a href="ViewStaff_Superadmin.jsp" class="btn-getstarted">View Staff</a></li>
          <!-- <li><a href="#" class="btn-getstarted">Approve/Disapprove Leave</a></li> -->
          <li><a href="viewShiftSadmin.jsp" class="btn-getstarted">View Shift </a></li>
           <li><a href="index.html" class="btn-getstarted" style="padding-right:30px">Logout</a></li>
        </ul>
        <i class="mobile-nav-toggle d-xl-none bi bi-list"></i>
      </nav>

   

    </div>
  </header>

  <main class="main">
     <div class="row justify-content-top" >
      <center><h2 style=color:white;background-color:gray;width:300px>View Staff</h2></center>
        
					    <% 
					      String id=request.getParameter("id");
						  		Connection con = ConnectionDB.getCon();
						  		PreparedStatement ps = con.prepareStatement("select * from shift_tbl where id=?");
						  		ps.setString(1,id);
						  		ResultSet rs = ps.executeQuery();
						  		%>
						  		 
						  		<% 
						  		if(rs.next())
						  		{
						  		%>
						  		 <form action="AssignShiftStaff" class="bg-light p-5 contact-form" method="post">
                    
                   
                    <input type="hidden" name="id" value="<%= rs.getInt(1) %>">
                     <!-- <div class="form-group"> -->
                      <div class="col-sm-12">
                    <label for="name">Staff Email:</label>
                    <input type="text" id="email" class="form-control" name="email" Placeholder="Enter Staff Email"><br>
                    </div>
                 <div class="col-sm-12">
                  <label for="name">Assign Leave Day:</label>
                    <select id="branch" name="week" class="form-control" >
							<option value="week">Select</option>
  							<option value="Monday">Monday</option>
  							<option value="Tuesday">Tuesday</option>
  							<option value="Wednesday">Wednesday</option>
  							<option value="Thursday">Thursday</option>
  							<option value="Friday">Friday</option>
  							<option value="Saturday">Saturday</option>
							</select>
                    </div><br>
              <div class="col-sm-12">
                    <label for="name">In Time:</label>
                    <input type="text" id="name" class="form-control" name="intime" value="<%= rs.getString(2) %>"><br>
                    </div>
                    <!--  <div class="form-group"> -->
              <div class="col-sm-12">
                    <label for="name">Out Time:</label>
                    <input type="text" id="email" name="outtime" class="form-control" value="<%= rs.getString(3) %>"><br>
                   </div>
                    <div class="form-group">
              <div class="col-sm-12">
               <label for="name">Shift:</label>
                    <input type="text" id="contact" name="shift" class="form-control"  value="<%= rs.getString(4) %>"><br>
                    </div>
                     <div class="form-group">
  				<div class="col-sm-12">
                    <label for="name">Week Day From:</label>
                    <input type="text" id="dept" name="day1" class="form-control"  value="<%= rs.getString(5) %>"><br>
                    </div>
                          <div class="col-sm-12">
                    <label for="name">Week Day To:</label>
                    <input type="text" id="dept" name="day2" class="form-control"  value="<%= rs.getString(6) %>"><br>
                    </div>  
             <%--  <div class="col-sm-12">
                    <label for="name">Department:</label>
                    <input type="text" id="dept" name="dept" class="form-control"  value="<%= rs.getString(5) %>"><br>
                    </div>
              <div class="col-sm-12">
                    <label for="name">Year:</label>
                    <input type="text" id="dept" name="year" class="form-control"  value="<%= rs.getString(6) %>"><br>
                    </div>  --%>
                    <center><button class="btn btn-warning py-3 px-5" type="submit">Assign</button></center>
               
						  		 <%-- <tr align="center"><td ><h3 style="color:white;">ID :</h3></td><td><h3  style="color: white;"><%=rs.getInt(1)%></h3></td></tr>
                    <tr align="center"><td><h3 style="color:white;">Name:</h3></td><td><h3  style="color: white;"><%=rs.getString(2)%></h3></td></tr>
                    <tr align="center"><td><h3 style="color:white;">Mail ID::</h3></td><td><h3  style="color: white;"><%=rs.getString(3)%></h3></td></tr>
                    <tr align="center"><td><h3 style="color:white;">Contact No:</h3></td><td><h3  style="color: white;"><%=rs.getString(4)%></h3></td></tr>
                    <tr align="center"><td><h3 style="color:white;">Department :</h3></td><td><h3  style="color: white;"><%=rs.getString(5)%></h3></td></tr> --%>
                    
						<%
                }
                %>

						  
						
						 
						</div>
						</div>
						  
             
					 </form>
    </div>
  </div>
<!-- End Contact Form -->
  </main>

  <!-- Scroll Top -->
  <a href="#" id="scroll-top" class="scroll-top d-flex align-items-center justify-content-center"><i class="bi bi-arrow-up-short"></i></a>

  <!-- Preloader -->
  <div id="preloader"></div>

  <!-- Vendor JS Files -->
  <script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
  <script src="assets/vendor/php-email-form/validate.js"></script>
  <script src="assets/vendor/aos/aos.js"></script>
  <script src="assets/vendor/glightbox/js/glightbox.min.js"></script>
  <script src="assets/vendor/purecounter/purecounter_vanilla.js"></script>
  <script src="assets/vendor/swiper/swiper-bundle.min.js"></script>

  <!-- Main JS File -->
  <script src="assets/js/main.js"></script>

</body>

</html>
