/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package library.mylibrary.com;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import library.auth.com.Login;

import library.book.com.Book;


public class MyLibraryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Login user = (Login) request.getSession().getAttribute("UserLogged");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        MyLibraryDAO dao = new MyLibraryDAO();
        List<Book> myBooks = dao.getMyBooks(user.getId());

        request.setAttribute("myBooks", myBooks);
        request.getRequestDispatcher("UserLibrary.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}