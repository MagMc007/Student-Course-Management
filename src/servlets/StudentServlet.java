package servlets;

import util.DBUtil;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        RequestDispatcher rd = request.getRequestDispatcher("student.html");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String action = request.getParameter("action");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBUtil.getConnection()) {

            if ("create".equals(action)) {
                String sql = "INSERT INTO student VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1,request.getParameter("id"));
                ps.setString(2, request.getParameter("name"));
                ps.setString(3, request.getParameter("department"));
                ps.executeUpdate();
                out.println("<p class='success'>Student inserted successfully</p>");

            } else if ("read".equals(action)) {
                String sql = "SELECT * FROM student";
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();

                out.println("<h3>Student List</h3>");
                out.println("id \t\t\t\t| name\t\t\t\t| department <br><br>");
                while (rs.next()) {
                    out.println(
                            rs.getString("id") + "\t|" +
                                    rs.getString("name") + "\t|" +
                                    rs.getString("department") + "<br>"
                    );
                }

            } else if ("update".equals(action)) {
                String sql = "UPDATE student SET name=?, department=? WHERE id=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, request.getParameter("name"));
                ps.setString(2, request.getParameter("department"));
                ps.setString(3, request.getParameter("id"));
                // check if trully updated a student
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    out.println("<p class='success'>Student updated successfully</p>");
                } else {
                    out.println("<p class='error'>No student found with the provided ID</p>");
                }

            } else if ("delete".equals(action)) {
                String sql = "DELETE FROM student WHERE id=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, request.getParameter("id"));
                // check if an existing id is inserted by admin
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    out.println("<p class='success'>Student deleted successfully</p>");
                } else {
                    out.println("<p class='error'>No student found with the given ID</p>");
                }
            }

        } catch (Exception e) {
            out.println("<p class='error'>Error: " + e.getMessage() + "</p>");
        }

        RequestDispatcher rd = request.getRequestDispatcher("student.html");
        rd.include(request, response);
    }

}
