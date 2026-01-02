package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;

public class ConfirmationServlet extends HttpServlet {

    private String universityName;

    @Override
    public void init() throws ServletException {
        universityName = getServletContext().getInitParameter("universityName");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String studentName = (String) session.getAttribute("studentName");
        String studentId = (String) request.getAttribute("studentId");
        String courseCode = (String) request.getAttribute("courseCode");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>" + universityName + "</h2>");
        out.println("<p>Student ID: " + studentId + "</p>");
        out.println("<p>Student Name: " + studentName + "</p>");
        out.println("<p>Course Code: " + courseCode + "</p>");
        out.println("<h3>Registration Successful!</h3>");
    }
}
