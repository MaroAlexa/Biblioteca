<%-- 
    Document   : book
    Created on : 2 jul 2026, 20:54:06
    Author     : alexa
--%>

<%@page import="library.book.com.Book"%>
<%@page import="java.util.List"%>
<%@page import="library.auth.com.Login"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
        <title>Library</title>
    </head>

    <body>

        <%
            Login user = (Login) session.getAttribute("UserLogged");
            List<Book> bookList = (List<Book>) request.getAttribute("bookList");
            List<Integer> bookEnrollmentList = (List<Integer>) request.getAttribute("bookEnrollmentList");
        %>

        <nav class="navbar bg-primary" data-bs-theme="dark">
            <a class="navbar-brand" href="BookServlet" style="margin-left: 15px">
                Library welcome <%=user.getName()%>
            </a>
        </nav>

        <div class="container mt-4">

            <div class="row">

                <% String category = "";
                   boolean firstTable = true;
                %>

                <% for (Book book : bookList) { %>

                <% if (!book.getCategory().equals(category)) { %>

                    <% if (!firstTable) { %>
                        </tbody>
                        </table>
                    </div>
                    <% } %>

                    <h2 class="mt-4 mb-3 text-primary"><%= book.getCategory() %></h2>

                    <div class="table-responsive">
                        <table class="table table-striped table-hover table-bordered align-middle">
                            <thead class="table-dark">
                                <tr>
                                    <th>Book</th>
                                    <th>Author</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>

                    <%
                        firstTable = false;
                    %>

                <% } %>

                <tr>
                    <td><strong><%= book.getTitle() %></strong></td>
                    <td><%= book.getAuthor() %></td>

                    <td>
                        <%
                            
                            String scope = bookEnrollmentList.contains(book.getId()) ? "Delete" : "Add";
                            String style = bookEnrollmentList.contains(book.getId()) ? "danger" : "primary";
                        %>

                        <form method="POST" action="EnrollmentServlet?scope=<%= scope %>">
                            <input type="hidden" name="userId" value="<%= user.getId() %>">
                            <input type="hidden" name="bookId" value="<%= book.getId() %>">
                            <input type="hidden" name="enrollmentId" value="<%= user.getEnrollmentId() %>">

                            <button class="btn btn-<%= style %>">
                                <%= scope.equals("Add") ? "Add to my Library" : "Remove" %>
                            </button>
                        </form>
                    </td>
                </tr>

                <%
                    category = book.getCategory();
                %>

                <% } %>

                <% if (!bookList.isEmpty()) { %>
                    </tbody>
                    </table>
                </div>
                <% } %>

            </div>
        </div>

    </body>
</html>