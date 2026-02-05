<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="com.guardianshield.*" %>
<%@page import="java.util.*" %>
<%@page import="java.sql.*"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
  <meta charset="utf-8">
  <meta content="width=device-width, initial-scale=1.0" name="viewport">
  <title>Contact - Guardian Shield</title>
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

<body class="contact-page" style="background-image:url(assets/img/secure_college.jpg);background-size:cover;background-repeat:no-repeat;">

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
          
        
          <!-- <li class="dropdown"><a href="#"><span>Dropdown</span> <i class="bi bi-chevron-down toggle-dropdown"></i></a>
            <ul>
              <li><a href="#">Dropdown 1</a></li>
              <li class="dropdown"><a href="#"><span>Deep Dropdown</span> <i class="bi bi-chevron-down toggle-dropdown"></i></a>
                <ul>
                  <li><a href="#">Deep Dropdown 1</a></li>
                  <li><a href="#">Deep Dropdown 2</a></li>
                  <li><a href="#">Deep Dropdown 3</a></li>
                  <li><a href="#">Deep Dropdown 4</a></li>
                  <li><a href="#">Deep Dropdown 5</a></li>
                </ul>
              </li>
              <li><a href="#">Dropdown 2</a></li>
              <li><a href="#">Dropdown 3</a></li>
              <li><a href="#">Dropdown 4</a></li>
            </ul>
          </li>
          <li><a href="contact.html">Contact</a></li> -->
        </ul>
        <i class="mobile-nav-toggle d-xl-none bi bi-list"></i>
      </nav>

   

    </div>
  </header>

  <main class="main">
  <div class="row justify-content-top" >
      <center><h2 style=color:white;background-color:gray;width:300px>View Staff Leave</h2></center>
     <!--  <table class="table table-success table-striped" style="max-width: 800px;">
        <thead>
          <tr style="color:skyblue">
            <th scope="col">Id</th>
            <th scope="col">Name</th>
            <th scope="col">Location</th>
            <th scope="col">Email</th>
            <th scope="col">Contact</th>
           
            <th scope="col">Status</th>
            <th scope="col">Action</th>
            
            
            <th scope="col">Action</th>
          </tr>
        </thead>
        <tbody> -->
          <%
        Statement statement = null;
        ResultSet rs = null;
        boolean hasRecords = false;

        try {
          Connection con = ConnectionDB.getCon();
          String sql = "select * from leave_tbl where status = 'Pending'";
          PreparedStatement ps = con.prepareStatement(sql);
          rs = ps.executeQuery();
          
          // Check if there are records in the result set
          if (rs.isBeforeFirst()) {
            hasRecords = true;
          }
      %>
      
      <% if (hasRecords) { %>
      <table class="table table-success table-striped" style="max-width: 800px;margin-left:200px">
        <thead>
          <tr style="color:skyblue">
            <th scope="col">Id</th>
            <th scope="col">Date From</th>
            <th scope="col">Date To</th>
            <th scope="col">Type</th>
            <th scope="col">Subtype</th>
            <th scope="col">Reason</th>
            <th scope="col">Action</th>
            <th scope="col">Action</th>
            
            
          </tr>
        </thead>
        <tbody>
          <%
            while (rs.next()) {
          %> 
          <tr>
            <td scope="row"> <%= rs.getInt("id") %> </td>
            <td scope="row"> <%= rs.getString(2) %> </td>
            <td scope="row"> <%= rs.getString(3) %> </td>
            <td scope="row"> <%= rs.getString(4) %> </td>
            <td scope="row"> <%= rs.getString(5) %> </td>
            <td scope="row"> <%= rs.getString(6) %> </td>
            <td>
              <a href="ApproveLeave.jsp?id=<%= rs.getInt("id") %>" onclick="return confirm_alert(this);" class="btn btn-danger">Approve</a>
            </td>
            <td>
              <a href="disapproveLeave.jsp?id=<%= rs.getInt("id") %>" onclick="return confirm_alert(this);" class="btn btn-danger">Disapprove</a>
            </td>
          </tr>
          <%
            }
          %>
        </tbody>
     </table>
      <% } else { %>
        <div class="alert alert-info" role="alert" style="text-align: center; max-width: 800px;">
          No records pending for approval.
        </div>
      <% }
        } catch(Exception e) {
          e.printStackTrace();
        }
      %> 
    </div>
  </main>
      
    </div>
  
<!-- End Contact Form -->
 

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

</body>
</html>