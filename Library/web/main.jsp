<%-- 
    Document   : main
    Created on : 2 jul 2026, 20:54:15
    Author     : alexa
--%>
<%@page import="library.auth.com.Login"%>
<%@page import="java.util.List"%>
<%@page import="library.book.com.Book"%>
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
        %>

        <nav class="navbar bg-primary" data-bs-theme="dark">
            
            <a class="navbar-brand" href="BookServlet" style="margin-left: 15px">
                Library welcome <%=user.getName()%>
            </a>

            <div class="ms-auto" style="margin-right: 15px">
                <a href="UserLibraryServlet" class="btn btn-light">
                    📚 My Library
                </a>
            </div>

        </nav>

        <div class="container" style="margin-top:20px">
            <div class="row row-cols-1 row-cols-md-3 g-4">

                <% for (Book book : bookList) { %>

                <div class="col d-flex align-items-stretch">
                    <div class="card h-100 w-100">

                        <img src="<%=book.getPhoto()%>" class="card-img-top"
                             style="height: 200px; object-fit: cover;">

                        <div class="card-body d-flex flex-column">

                            <h5 class="card-title"><%=book.getTitle()%></h5>
                            <h6 class="text-muted"><%=book.getAuthor()%></h6>

                            <p class="card-text flex-grow-1">
                                <%=book.getDescription()%>
                            </p>

                            <p class="badge bg-secondary">
                                <%=book.getCategory()%>
                            </p>

                            <form action="EnrollmentServlet?scope=Add" method="post">
                                <input type="hidden" name="userId" value="<%=user.getId()%>">
                                <input type="hidden" name="bookId" value="<%=book.getId()%>">

                                <button class="btn btn-success mt-auto">
                                    Add to my library
                                </button>
                            </form>

                        </div>
                    </div>
                </div>

                <% } %>

            </div>
        </div>

    </body>
</html>