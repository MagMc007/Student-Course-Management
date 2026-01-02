package servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentId = request.getParameter("studentId");
        String studentName = request.getParameter("studentName");
        String courseCode = request.getParameter("courseCode");

        // Store student name in session
        HttpSession session = request.getSession();
        session.setAttribute("studentName", studentName);

        // Pass data to confirmation servlet
        request.setAttribute("studentId", studentId);
        request.setAttribute("courseCode", courseCode);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("confirm");

        dispatcher.forward(request, response);
    }
}
