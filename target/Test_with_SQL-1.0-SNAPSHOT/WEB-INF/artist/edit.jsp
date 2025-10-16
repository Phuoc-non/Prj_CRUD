<%-- 
    Document   : list
    Created on : Sep 18, 2025, 10:15:48?AM
    Author     : Asus
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@include file="/WEB-INF/includes/header.jsp" %>
        <main class="container">
            <div class="bg-body-tertiary p-5 rounded">
                <h1>Edit artist</h1>
                <!-- Kiem tra co found dc hay chx -->
                <c:if test="${empty edit}" >
                    <h2 style="color: red">
                    Not Found Artist!!
                </h2> 
                </c:if>
                <c:if test="${not empty edit}">
                    
                    <form method="Post" action="artist" >                  
                    <label>Id: <input type="text" name="id" value="${param.id}" readonly></label>
                    <br>
                    <label>Name: <input type="text" name="name" value="${edit.name}"></label>
                    <br>
                    <input type="submit" value="edit" name="submit" />
                    <input type="reset" value="clear" />

                </form>
                </c:if>
  
            </div>
        </main>
        <script
            src="../assets/dist/js/bootstrap.bundle.min.js"
            class="astro-vvvwv3sm"
        ></script>
    </body>
</html>
<%@include file="/WEB-INF/includes/footer.jsp" %>