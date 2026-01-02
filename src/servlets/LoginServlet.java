package servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Simple hardcoded authentication (exam standard)
        if ("admin".equals(username) && "admin123".equals(password)) {

            HttpSession session = request.getSession();
            session.setAttribute("user", username);

            RequestDispatcher rd =
                    request.getRequestDispatcher("student");

            rd.forward(request, response);

        } else {
            response.sendRedirect("login.html");
        }
    }
}
