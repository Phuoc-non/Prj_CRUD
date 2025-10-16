<%-- 
    Document   : list
    Created on : Sep 18, 2025, 10:15:48?AM
    Author     : Asus
--%>
<!DOCTYPE html>
<%--JSP of comment--%>
<%@include file="/WEB-INF/includes/header.jsp" %>
        <main class="container">
            <div class="bg-body-tertiary p-5 rounded">
                <h1>Artist list</h1>
                <%
                    List<Artist> ArtistList = (List<Artist>) request.getAttribute("artist");
                %>


                <table class="table">
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Action</th>
                    </tr>
                    <%for (Artist ar : ArtistList) {
                    %>
                    <tr>
                        <td><% out.print(ar.getId()); %></td>
                        <td><% out.print(ar.getName()); %></td>
                        <td>
                            <a href="http://localhost:8080/ArtistServlet/artist?view=edit&id=<%=ar.getId()%>" class="btn btn-primary">Edit</a>
                             
                             <a href="http://localhost:8080/ArtistServlet/artist?view=delete&id=<%=ar.getId()%>" class="btn btn-danger">Delete</a>
                            </td>
                    </tr>
                    <%
                        }
                    %>

                </table>

            </div>
        </main>
                        <%@include file="/WEB-INF/includes/footer.jsp" %>
