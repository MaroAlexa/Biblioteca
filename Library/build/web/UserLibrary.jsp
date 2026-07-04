<%-- 
    Document   : UserLibrary
    Created on : 2 jul 2026, 21:14:49
    Author     : alexa
--%>
<%@page import="java.util.List"%>
<%@page import="library.book.com.Book"%>
<%@page import="library.auth.com.Login"%>

<%
    Login user = (Login) session.getAttribute("UserLogged");
    List<Book> myBooks = (List<Book>) request.getAttribute("myBooks");
%>

<!DOCTYPE html>
<html>
<head>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>

<body>

<nav class="navbar bg-primary text-white">
    <div class="container">
        <a href="BookServlet" class="navbar-brand text-white">
            My Library - <%= user.getName() %>
        </a>
    </div>
</nav>

<div class="container mt-4">

    <div class="row">

        <% 
            if (myBooks == null || myBooks.isEmpty()) { 
        %>
            <div class="col-12 text-center mt-4">
                <div class="alert alert-warning">Tu biblioteca está vacía. No tienes libros asignados.</div>
            </div>
        <% 
            } else { 
                for (Book b : myBooks) { 
        %>

        <div class="col-md-4 mb-3">

            <div class="card">

                <img src="<%= b.getPhoto() %>" class="card-img-top" style="height: 350px; object-fit: cover;">

                <div class="card-body">
                    <h5><%= b.getTitle() %></h5>
                    <p><%= b.getAuthor() %></p>

                    <form action="EnrollmentServlet?scope=Delete" method="POST">
                        
                        <input type="hidden" name="bookId" value="<%= b.getId() %>">
                        
                        <button class="btn btn-danger w-100">
                            Remove
                        </button>
                    </form>

                </div>

            </div>

        </div>

        <% 
                } 
            } 
        %>

    </div>

</div>

</body>
</html>