/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import user.UserDAO;
import user.UserDTO;
import user.UserError;
import validation.Validation;

/**
 *
 * @author hd
 */
@WebServlet(name = "CreateUserController", urlPatterns = {"/CreateUserController"})
public class CreateUserController extends HttpServlet {

    private static final String ERROR = "register.jsp";
    private static final String SUCCESS = "login.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        UserDAO dao = new UserDAO();
        UserError userError = new UserError();
        Validation validation = new Validation();
        try {
            String userID = request.getParameter("userID").trim().toUpperCase();
            String fullName = request.getParameter("fullName").trim();
            String password = request.getParameter("password");
            String confirm = request.getParameter("confirm");
            String gmail = request.getParameter("gmail").trim().toLowerCase();
            String address = request.getParameter("address").trim();
            String roleID = "US";
            int status = 1;

            boolean valid = true;

            if (!userID.matches("^[A-Za-z][A-Za-z0-9@#$%^&+=_-]*$")) {
                userError.setUserID("UserID phải bắt đầu bằng chữ cái, không chứa khoảng trắng!<br>");
                valid = false;
            }
            if (!fullName.matches("^[A-Za-zÀ-Ỹà-ỹ\\s]+$")) {
                userError.setFullName("Họ và tên không được chứa số hoặc ký tự đặc biệt!<br>");
                valid = false;
            }
            if (!gmail.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
                userError.setGmail("Gmail không hợp lệ!");
                valid = false;
            }
            if (!password.equals(confirm)) {
                userError.setConfirm("Hai mật khẩu không giống nhau!");
                valid = false;
            }
            if (!address.matches("^[A-Za-zÀ-Ỹà-ỹ0-9\\s]+$")) {
                userError.setAddress("Tên đường k được có kí tự đặc biệt!");
                valid = false;
            }
            


            if (!valid) {
                request.setAttribute("USER_ERROR", userError);
                request.getRequestDispatcher(ERROR).forward(request, response);
                return;
            }

            boolean checkValidation = dao.checkDuplicate(userID, gmail);
            if (checkValidation) {
                System.out.println("UserID hoặc Gmail đã tồn tại!");
                userError.setUserID("UserID hoặc Gmail đã tồn tại!");
                url = ERROR;
            }

            UserDTO user = new UserDTO(userID, fullName, password, roleID, gmail, address, status);
            boolean checkInsert = dao.insertUser(user);
            if (checkInsert) {
                url = SUCCESS;
            }

        } catch (Exception e) {
            log("Error at CreateUserController: " + e.getMessage());
            if (e.getMessage().contains("duplicate")) {
                userError.setUserID("UserID đã tồn tại!");
            }
            request.setAttribute("USER_ERROR", userError);
        } finally {
            request.setAttribute("USER_ERROR", userError);
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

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
        processRequest(request, response);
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
        processRequest(request, response);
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
