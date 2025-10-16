<%-- 
    Document   : list
    Created on : Sep 18, 2025, 10:15:48?AM
    Author     : Asus
--%>
<%@include file="/WEB-INF/includes/header.jsp" %>
        
<!-- http://localhost:8080/ArtistServlet/artist == ${pageContext.request.contextPath}/artist -->
                <h1>Create artist</h1>
                <form method="Post" action="${pageContext.request.contextPath}/artist" >
                   
            <label>Id: <input type="text" name="id"></label>
            <br>
             <label>Name: <input type="text" name="name"></label>
            <br>
            <input type="submit" value="create" name="submit" />
            <input type="reset" value="clear" />
        </form>
            
        
<%@include file="/WEB-INF/includes/footer.jsp" %>
