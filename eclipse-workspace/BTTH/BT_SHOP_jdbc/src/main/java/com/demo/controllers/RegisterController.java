package com.demo.controllers;

import java.io.IOException;

import com.demo.services.UserService;
import com.demo.services.impl.UserServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet(urlPatterns = "/register")
public class RegisterController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    
    private UserService userService = new UserServiceImpl();

    /**
     * Hiển thị trang register.jsp
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("account") != null) {
            resp.sendRedirect(req.getContextPath() + "/admin/home");
            return;
        }
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/register.jsp");
        dispatcher.forward(req, resp);
    }

    /**
     * Xử lý dữ liệu từ form đăng ký
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // 1. Lấy dữ liệu từ form
        String email = req.getParameter("email");
        String username = req.getParameter("username");
        String fullname = req.getParameter("fullname");
        String password = req.getParameter("password");
        String repassword = req.getParameter("repassword");
        String phone = req.getParameter("phone"); // Đã lấy phone

        // 2. SỬA LỖI: KIỂM TRA CÁC TRƯỜNG BẮT BUỘC (NOT NULL) VÀ PASSWORD
        String alertMessage = null;
        
        // Kiểm tra các trường NOT NULL trong DB
        if (username == null || username.trim().isEmpty()) {
            alertMessage = "Tên đăng nhập không được để trống!";
        } else if (email == null || email.trim().isEmpty()) {
            alertMessage = "Email không được để trống!";
        } else if (password == null || password.trim().isEmpty()) {
            alertMessage = "Mật khẩu không được để trống!";
        } else if (phone == null || phone.trim().isEmpty()) {
            alertMessage = "Số điện thoại không được để trống!";
        } else if (fullname == null || fullname.trim().isEmpty()) {
            alertMessage = "Họ tên không được để trống!";
        } else if (!password.equals(repassword)) {
            alertMessage = "Nhập lại mật khẩu không khớp!";
        }

        if (alertMessage != null) {
            req.setAttribute("alert", alertMessage);
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }

        // 3. Kiểm tra TỒN TẠI (Logic cũ)
        if (userService.checkExistEmail(email)) {
            req.setAttribute("alert", "Email đã tồn tại!");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }

        if (userService.checkExistUsername(username)) {
            req.setAttribute("alert", "Tài khoản đã tồn tại!");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }
        
        // 4. Gọi service để thực hiện đăng ký
        boolean isSuccess = userService.register(email, password, username, fullname, phone);
        
        if (isSuccess) {
            resp.sendRedirect(req.getContextPath() + "/login");
        } else {
            // Lỗi System error! chỉ xảy ra khi lỗi DB
            req.setAttribute("alert", "System error! Lỗi hệ thống khi lưu dữ liệu.");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
        }
    }
}