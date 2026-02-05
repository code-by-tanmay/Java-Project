<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*, com.itextpdf.text.*, com.itextpdf.text.pdf.*, java.io.*" %>

<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="utf-8">
  <meta content="width=device-width, initial-scale=1.0" name="viewport">
  <title>Security Duty Management</title>
  <link href="assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
  <link href="assets/css/main.css" rel="stylesheet">
</head>

<body class="contact-page" style="background-image:url(assets/img/secure_college.jpg);background-size:cover;background-repeat:no-repeat;">

<header class="header d-flex align-items-center sticky-top">
  <div class="container-fluid container-xl position-relative d-flex align-items-center">
    <h1 class="sitename">Admin Dashboard</h1>
    <nav class="navmenu">
      <ul>
        <li><a href="Admindashboard.html" class="btn-getstarted">Home</a></li>
        <li><a href="ViewStaff.jsp" class="btn-getstarted">View Staff</a></li>
        <li><a href="viewLeave.jsp" class="btn-getstarted">View Leave</a></li>
        <li><a href="viewQRLogs.jsp" class="btn-getstarted">View QR Scan Logs</a></li>
        <li><a href="index.html" class="btn-getstarted" style="padding-right:20px">Logout</a></li>
      </ul>
    </nav>
  </div>
</header>

<main class="main">
  <div class="container">
    <center><h2 class="text-white bg-gray p-2" style="width:300px;;background-color:gray; margin-top:40px">View QR Scan Logs</h2></center>
    
    <form method="GET" action="viewQRLogs.jsp">
      <div class="input-group mb-3" style="max-width: 500px; margin: auto;">
        <input type="date" name="searchDate" class="form-control" value="<%= request.getParameter("searchDate") != null ? request.getParameter("searchDate") : "" %>">
        <input type="text" name="searchEmpId" class="form-control" placeholder="Enter Employee ID" value="<%= request.getParameter("searchEmpId") != null ? request.getParameter("searchEmpId") : "" %>">
        <button class="btn btn-primary" type="submit">Search</button>
      </div>
    </form>

    <%
      Connection con = null;
      PreparedStatement ps = null;
      ResultSet rs = null;
      boolean hasRecords = false;
      String searchDate = request.getParameter("searchDate");
      String searchEmpId = request.getParameter("searchEmpId");

      try {
          Class.forName("com.mysql.cj.jdbc.Driver");
          con = DriverManager.getConnection("jdbc:mysql://localhost:3306/guardianshield", "root", "");

          String sql = "SELECT * FROM attendance WHERE 1=1";
          if ((searchDate != null && !searchDate.trim().isEmpty()) || (searchEmpId != null && !searchEmpId.trim().isEmpty())) {
              if (searchDate != null && !searchDate.trim().isEmpty()) {
                  sql += " AND DATE(dateTime) = ?";
              }
              if (searchEmpId != null && !searchEmpId.trim().isEmpty()) {
                  sql += " AND empid = ?";
              }
          }
          ps = con.prepareStatement(sql);

          int paramIndex = 1;
          if (searchDate != null && !searchDate.trim().isEmpty()) {
              ps.setString(paramIndex++, searchDate);
          }
          if (searchEmpId != null && !searchEmpId.trim().isEmpty()) {
              ps.setString(paramIndex++, searchEmpId);
          }

          rs = ps.executeQuery();
    %>

    <table class="table table-success table-striped" style="max-width: 800px; margin: auto;">
      <thead>
        <tr>
          <th>Id</th>
          <th>Emp Id</th>
          <th>Gate No</th>
          <th>Date Time</th>
        </tr>
      </thead>
      <tbody>
        <%
          while (rs.next()) {
              hasRecords = true;
        %>
          <tr>
            <td><%= rs.getInt("id") %></td>
            <td><%= rs.getString("empid") %></td>
            <td><%= rs.getString(3) %></td>
            <td><%= rs.getString(8) %></td>
          </tr>
        <%
          }
        %>
      </tbody>
    </table>

    <% if (!hasRecords) { %>
      <div class="alert alert-info text-center">No records found</div>
    <% } %>

    <% } catch (Exception e) { e.printStackTrace(); %>
      <div class="alert alert-danger text-center">Error loading data.</div>
    <% } finally {
        if (rs != null) rs.close();
        if (ps != null) ps.close();
    }
    %>
    
    <% if (hasRecords) { %>
      <div class="text-center mt-3">
        <form action="PdfExportServlet" method="post">
          <input type="hidden" name="searchDate" value="<%= searchDate %>">
          <input type="hidden" name="searchEmpId" value="<%= searchEmpId %>">
          <button type="submit" class="btn btn-warning">Download PDF</button>
        </form>
      </div>
    <% } %>
  </div>
</main>

<script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>
