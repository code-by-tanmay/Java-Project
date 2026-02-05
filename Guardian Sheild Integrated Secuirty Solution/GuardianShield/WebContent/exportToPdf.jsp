<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="java.sql.*"%>
<%@ page import="java.sql.*, com.itextpdf.text.*, com.itextpdf.text.pdf.*, java.io.*" %>

<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="utf-8">
  <meta content="width=device-width, initial-scale=1.0" name="viewport">
  <title>Security Duty Management</title>
  <meta name="description" content="">
  <meta name="keywords" content="">

  <!-- Favicons -->
  <link href="assets/img/security.png" rel="icon">
  <link href="assets/img/apple-touch-icon.png" rel="apple-touch-icon">

  <!-- Fonts -->
  <link href="https://fonts.googleapis.com" rel="preconnect">
  <link href="https://fonts.gstatic.com" rel="preconnect" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Open+Sans:ital,wght@0,300;0,400;0,500;0,600;0,700;0,800;1,300;1,400;1,500;1,600;1,700;1,800&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&family=Raleway:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap" rel="stylesheet">

  <!-- Vendor CSS Files -->
  <link href="assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
  <link href="assets/vendor/bootstrap-icons/bootstrap-icons.css" rel="stylesheet">
  <link href="assets/vendor/aos/aos.css" rel="stylesheet">
  <link href="assets/vendor/glightbox/css/glightbox.min.css" rel="stylesheet">
  <link href="assets/vendor/swiper/swiper-bundle.min.css" rel="stylesheet">

  <!-- Main CSS File -->
  <link href="assets/css/main.css" rel="stylesheet">

  <!-- =======================================================
  * Template Name: Mentor
  * Template URL: https://bootstrapmade.com/mentor-free-education-bootstrap-theme/
  * Updated: Aug 07 2024 with Bootstrap v5.3.3
  * Author: BootstrapMade.com
  * License: https://bootstrapmade.com/license/
  ======================================================== -->
</head>

<body class="index-page">

  <header id="header" class="header d-flex align-items-center sticky-top">
    <div class="container-fluid container-xl position-relative d-flex align-items-center">

      <a href="index.html" class="logo d-flex align-items-center me-auto">
        <!-- Uncomment the line below if you also wish to use an image logo -->
        <!-- <img src="assets/img/logo.png" alt=""> -->
        <h1 class="sitename">Admin Dashboard</h1>
      </a>

      <nav id="navmenu" class="navmenu">
        <ul>
          <li><a href="Admindashboard.html" class="btn-getstarted">Home<br></a></li>
          <li><a href="ViewStaff.jsp" class="btn-getstarted">View Staff</a></li>
        <!--    <li><a href="#" class="btn-getstarted">Approve/Disapprove Staff</a></li> -->
          <li><a href="viewLeave.jsp" class="btn-getstarted">View Leave</a></li>
          <!-- <li><a href="#" class="btn-getstarted">Approve/Disapprove Leave</a></li> -->
          <li><a href="viewQRLogs.jsp" class="btn-getstarted">View QR Scan logs</a></li>
           <li><a href="index.html" class="btn-getstarted" style="padding-right:30px">Logout</a></li>
          
        
        </ul>
        <i class="mobile-nav-toggle d-xl-none bi bi-list"></i>
      </nav>

      <!-- <a class="btn-getstarted" href="courses.html">Get Started</a> -->

    </div>
  </header>
<body class="contact-page" style="background-image:url(assets/img/secure_college.jpg);background-size:cover;background-repeat:no-repeat;">

    <main class="main">
        <div class="container" >
            <center><h2 style="color:white;background-color:gray;width:300px;margin-top:40px">View QR Scan Logs</h2></center>

                <form action="PdfExportServlet" method="post">


            <%
                Connection con = null;
                PreparedStatement ps = null;
                ResultSet rs = null;
                boolean hasRecords = false;

                try {
                    // Establish Database Connection
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/guardianshield", "root", "");

                    String sql;
                  
                        sql = "SELECT * FROM attendance";
                        ps = con.prepareStatement(sql);
                    

                    rs = ps.executeQuery();
            %>

            <table class="table table-success table-striped" style="max-width: 1200px;margin:auto">
                <thead>
                    <tr>
                        <th>Id</th>
                        <th>Emp Id</th>
                        <th>Gate No</th>
                        <th>Date Time</th>
                        <th>QR Latitude</th>
                        <th>QR Longitude</th>
                        <th>Scan Latitude</th>
                        <th>Scan Longitude</th>
                        <th>Distance in KM</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        while (rs.next()) {
                            hasRecords = true;
                    %>
                        <tr>
                            <td><%= rs.getInt("id") %></td>
                            <td><%= rs.getString(2) %></td>
                            <td><%= rs.getString(3) %></td>
                            <td><%= rs.getString(8) %></td>
                            <td><%= rs.getString(4) %></td>
                            <td><%= rs.getString(5) %></td>
                            <td><%= rs.getString(6) %></td>
                            <td><%= rs.getString(7) %></td>
                            <td><%= rs.getString(9) %></td>
                        </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>

            <%
                if (!hasRecords) {
            %>
                <div class="alert alert-info text-center">No records found</div>
            <%
                }
                } catch (Exception e) {
                    e.printStackTrace();
            %>
                <div class="alert alert-danger text-center">Error loading data.</div>
            <%
                } finally {
                    if (rs != null) rs.close();
                    if (ps != null) ps.close();
                }
            %>
        </div><br><br>
        <div class="text-left" style="margin-left:600px">
                                    <input type="submit" class="btn btn-warning" value="Download PDF"> 
                        </div>
				
 						</form>
 						    </main>
 						
    <script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>
