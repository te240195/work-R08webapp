package user;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TransferServlet")
public class TransferServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");

        if ("jsp_forward".equals(action)) {
            // result.jsp にフォワード
            RequestDispatcher dispatcher = request.getRequestDispatcher("/user/result.jsp");
            dispatcher.forward(request, response);
            
        } else if ("jsp_redirect".equals(action)) {
            // result.jsp にリダイレクト
            response.sendRedirect(request.getContextPath() + "/user/result.jsp");
            
        } else if ("servlet_forward".equals(action)) {
            // UserAddServlet にフォワード
            RequestDispatcher dispatcher = request.getRequestDispatcher("/UserAddServlet");
            dispatcher.forward(request, response);
            
        } else if ("servlet_redirect".equals(action)) {
            // UserAddServlet にリダイレクト
            response.sendRedirect(request.getContextPath() + "/UserAddServlet");
        }
    }
}