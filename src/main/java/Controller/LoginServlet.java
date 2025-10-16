/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.SQLException;
import model.User;

/**
 *
 * @author Asus
 */
//Rồi Servlet này có tác dụng gì, sao lại ko dùng ArtistServlet ?
@WebServlet(name = "LoginServerlet", urlPatterns = {"/login","/dang-nhap"})
public class LoginServlet extends HttpServlet {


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
         request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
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
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        //1.Goi vao DB xem co user
        UserDAO dao = new UserDAO();
        User loggedInUser= dao.login(username, password);
        //2. Tra ve trang thai
        if(loggedInUser != null){
            response.sendRedirect(getServletContext().getContextPath() + "/artist");//? à này là lấy context path trong Servlet, còn cái kia là trong jsp
            //3. Cap nhat trang thai vao phien lam viec cua user (sesion)
            HttpSession session = request.getSession();//Lấy session từ request của client, Server tự tạo ra session khi client gửi request.
            session.setAttribute("loggedInUser", loggedInUser);//lưu thông tin đăng nhập của User cho đến khi được logout hoặc trang web bị tắt.
        } else {
            response.sendRedirect(getServletContext().getContextPath() + "/login");
        }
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
