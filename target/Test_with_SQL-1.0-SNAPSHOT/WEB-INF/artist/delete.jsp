<%-- 
    Document   : list
    Created on : Sep 18, 2025, 10:15:48?AM
    Author     : Asus
--%>
<%--JSP of comment--%>
<%@include file="/WEB-INF/includes/header.jsp" %>
        <main class="container">
            <div class="bg-body-tertiary p-5 rounded">
                <h1>Delete Artist</h1>
                <!-- Kiem tra co found dc hay chx -->
                <%
                    Artist artist = (Artist) request.getAttribute("delete");
                    if (artist == null) {%>
                <h2 style="color: red">
                    Not Found Artist!!
                </h2> 
                <%} //<!-- if artist is not null-->
                //if else ph?i n?m trong cùng m?t block
                else {%>

                <div id="ok"><p>Are you sure to delete the Artist with id <%= artist.getId()%> </p>
                    <input type="submit" value="Delete" onclick="deleteArtist()" class="btn btn-danger"/>
                    <a href="${pageContext.request.contextPath}/artist" class="btn btn-primary">Back</a>
                </div>
                    
                <script>
                    function deleteArtist() {
                        const a = new XMLHttpRequest();
                        a.onload = function () {
                            document.getElementById("ok").innerHTML = this.responseText;
                        };
                        a.open("Post", "http://localhost:8080/ArtistServlet/artist");
                        // ?óng gói c? name và value vào body
                        a.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                        const params = "submit=" + encodeURIComponent("delete")
                                + "&id=" + encodeURIComponent("<%= artist.getId()%>")
                                + "&name=" + encodeURIComponent("<%= artist.getName()%>");

                        a.send(params); // g?i lên server
                    }
                </script>
                <%}%>
            </div>
        </main>
                <%@include file="/WEB-INF/includes/footer.jsp" %>
