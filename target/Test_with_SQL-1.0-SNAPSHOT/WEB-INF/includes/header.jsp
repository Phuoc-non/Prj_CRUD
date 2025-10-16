<%-- 
    Document   : header
    Created on : Oct 7, 2025, 8:18:57 AM
    Author     : Asus
--%>
<%@page import="model.User"%>
<%@page import="java.util.List"%>
<%@page import="model.Artist"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    User loggedUser = (User) session.getAttribute("loggedInUser");
%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="http://localhost:8080/ArtistServlet/assets/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/assets/css/sign-in.css" rel="stylesheet" type="text/css"/>

    </head>
    <body>
        <nav class="navbar navbar-expand-md navbar-dark fixed-top bg-dark">
            <div class="container-fluid">
                <a class="navbar-brand" href="#">FPT Music store</a>
                <button
                    class="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#navbarCollapse"
                    aria-controls="navbarCollapse"
                    aria-expanded="false"
                    aria-label="Toggle navigation"
                    >
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarCollapse">
                    <ul class="navbar-nav me-auto mb-2 mb-md-0">
                        <li class="nav-item">
                            <a class="nav-link active" 
                               aria-current="page" 
                               href="${pageContext.request.contextPath}/artist">
                                Artist
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" 
                               href="${pageContext.request.contextPath}/genre">
                                Genre
                            </a>
                        </li>

                    </ul>
                    <% if (loggedUser != null) {%>
                    <ul class="navbar-nav">
                        <li class="nav-item">
                            <a class="nav-link" 
                               aria-current="page" 
                               href="${pageContext.request.contextPath}/login">
                                Hi ${loggedInUser.username}, logout
                            </a>
                        </li>
                    </ul>
                    <%} else {%>
                    <ul class="navbar-nav">
                        <li class="nav-item">
                            <a class="nav-link" 
                               aria-current="page" 
                               href="${pageContext.request.contextPath}/login">
                                Login
                            </a>
                        </li>
                    </ul>
                    <%}%>
                </div>
            </div>
        </nav>
