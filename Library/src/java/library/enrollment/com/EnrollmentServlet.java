/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package library.enrollment.com;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import library.auth.com.Login;
import library.mylibrary.com.MyLibraryDAO;

/**
 *
 * @author alexa
 */
public class EnrollmentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Login user = (Login) request.getSession().getAttribute("UserLogged");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String scope = request.getParameter("scope");
        String bookIdStr = request.getParameter("bookId");

        MyLibraryDAO dao = new MyLibraryDAO();

        if (bookIdStr != null && !bookIdStr.trim().isEmpty()) {
            int userId = user.getId();
            int bookId = Integer.parseInt(bookIdStr);

            if ("Add".equalsIgnoreCase(scope)) {
                dao.addBook(userId, bookId);
                response.sendRedirect("BookServlet"); 
                return;
            } 
            else if ("Delete".equalsIgnoreCase(scope)) {
                dao.removeBook(userId, bookId);
                response.sendRedirect("UserLibraryServlet"); 
                return;
            }
        }

        response.sendRedirect("BookServlet");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("BookServlet");
    }
}