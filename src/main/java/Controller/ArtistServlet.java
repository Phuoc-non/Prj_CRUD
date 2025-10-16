/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import dao.ArtistDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import model.Artist;

/**
 *
 * @author Asus
 */
@WebServlet(name = "ArtistServlet", urlPatterns = {"/artist"})
public class ArtistServlet extends HttpServlet {
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String rq = request.getParameter("view");
        if (rq == null || rq.equals("list")) {
            ArtistDAO dao = new ArtistDAO();
            List<Artist> list = dao.getAll();
            //        response.setContentType("text/html;charset=UTF-8");
//        try (PrintWriter out = response.getWriter()) {
//            out.println("<h1> Danh sach </h1>");
//            
//            for (Artist a:list){
//                out.println(String.format("<p>ID: %d Name: %s</p>", a.getId(), a.getName()));
//            }
//        }

            request.setAttribute("artist", list);
            request.getRequestDispatcher("/WEB-INF/artist/list.jsp").forward(request, response);
        } else if (rq.equals("create")) {
            request.getRequestDispatcher("/WEB-INF/artist/create.jsp").forward(request, response);
        } else if (rq.equals("edit")) {
            int id = Integer.parseInt(request.getParameter("id"));

            ArtistDAO dao = new ArtistDAO();
            Artist artist = dao.getByID(id);

            request.setAttribute("edit", artist);
            request.getRequestDispatcher("/WEB-INF/artist/edit.jsp").forward(request, response);

            //du, vay la get se nhan gia tri va find id sau do lay name bi thay doi roi gui qua Post
        } else if (rq.equals("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));

            ArtistDAO dao = new ArtistDAO();
            Artist artist = dao.getByID(id);

            request.setAttribute("delete", artist);
            request.getRequestDispatcher("/WEB-INF/artist/delete.jsp").forward(request, response);
        }
        

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Create
        //Nhan request     
        String submit = request.getParameter("submit");
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        //Phan loai value name of submit
        if (submit.equals("create")) {
            //save object
            
            Artist artist = new Artist(id, name);
            //call create method
            ArtistDAO artistDAO = new ArtistDAO();
            int result = artistDAO.create(artist);
            //chuyen huong nguoi dung ve trang danh sach
            //http://localhost:8080/ArtistServlet/artist?view=list
            if (result == 1) {
                response.sendRedirect("/ArtistServlet/artist?view=list");
            } else {
                //Ve them lai neu id da co
                response.sendRedirect("/ArtistServlet/artist?view=create");
            }
        } //duma lam lộn thành find artist, ăn cuc dữ dậy chèn,duuuuuuuuuuuuuu.
        // ủa sau khi nhập trên thanh url thì nó sẽ hiện ra edit page đk, tức là sẽ hiện luôn cả name
        // vậy là có chức năng tìm kiếm.
        // sau khi tìm kiếm sẽ update.
        //uh, vậy là đang làm đúng rồi.
        else if (submit.equals("edit")) {
            
//            response.setContentType("text/html;charset=UTF-8");
//        try (PrintWriter out = response.getWriter()) {
//            out.print("ok");
//
//}

            Artist artist = new Artist(id, name);
            ArtistDAO dao = new ArtistDAO();
            int result = dao.update(artist);

//            request.setAttribute("edit", artist);
//            request.setAttribute("update", "success");
//            request.getRequestDispatcher("/artist/edit.jsp").forward(request, response);
            if (result == 1) {
                request.setAttribute("edit", artist);
                request.setAttribute("update", "success");
                request.getRequestDispatcher("/WEB-INF/artist/edit.jsp").forward(request, response);
                
            }

        }
        else if ("delete".equals(submit)){
        
            Artist artist = new Artist(id, name);
            ArtistDAO dao = new ArtistDAO();
            int result = dao.delete(artist);
            if(result ==1){
                 response.sendRedirect("/ArtistServlet/artist?view=list");
            }
            else{
            response.sendRedirect("/ArtistServlet/artist?view=delete&id="+id);}
            
        }
//        List<Artist> list = artistDAO.getAll();
//        request.setAttribute("artist", list);
//        request.getRequestDispatcher("/artist/list.jsp").forward(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
