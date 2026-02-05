package com.guardianshield;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@WebServlet("/PdfExportServlet")
public class PdfExportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=QR_Scan_Logs.pdf");
        
        try (OutputStream out = response.getOutputStream()) {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();
            
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
            Paragraph title = new Paragraph("QR Scan Logs", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph("\n"));
            
            PdfPTable table = new PdfPTable(4); // Adjust column count
            table.setWidthPercentage(100);
            
            String[] headers = {"ID", "Emp ID", "Gate No", "Date Time"};
            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Paragraph(header));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }
            
            Connection con = null;
            PreparedStatement ps = null;
            ResultSet rs = null;
            
            String searchDate = request.getParameter("searchDate");
            String searchEmpId = request.getParameter("searchEmpId");
            
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/guardianshield", "root", "");
                
                String sql = "SELECT id, empid, label, dateTime FROM attendance WHERE 1=1";
                if (searchDate != null && !searchDate.trim().isEmpty()) {
                    sql += " AND DATE(dateTime) = ?";
                }
                if (searchEmpId != null && !searchEmpId.trim().isEmpty()) {
                    sql += " AND empid = ?";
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
                while (rs.next()) {
                    table.addCell(String.valueOf(rs.getInt("id")));
                    table.addCell(rs.getString("empid"));
                    table.addCell(rs.getString("label"));
                    table.addCell(rs.getString("dateTime"));
                }
                
                document.add(table);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (rs != null) rs.close();
                    if (ps != null) ps.close();
                    //if (con != null) con.close();
                } catch (Exception ignored) {}
            }
            
            document.close();
        } catch (DocumentException e) {
            throw new IOException("Error generating PDF", e);
        }
    }
}