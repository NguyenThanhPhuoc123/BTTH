package com.demo.filters; // Nên đặt trong package rõ ràng

import java.io.IOException;

import com.demo.models.UserModel;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Giả sử UserModel nằm trong package vn.iotstar.models
// import vn.iotstar.models.UserModel; 
// Bạn cần thay thế bằng UserModel của dự án bạn

@WebFilter(urlPatterns = "/admin/*")
public class AdminFilter implements Filter {

    // Phương thức này có thể bỏ qua nếu không cần khởi tạo
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Khởi tạo (nếu cần)
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // 1. Ép kiểu an toàn (Luôn luôn là bước đầu tiên trong doFilter)
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false); // Dùng false để tránh tạo session mới không cần thiết

        // 2. Lấy đối tượng UserModel từ Session và kiểm tra kiểu dữ liệu
        UserModel user = null;
        if (session != null) {
            Object accountObj = session.getAttribute("account");
            
            // Đảm bảo đối tượng tồn tại VÀ đúng kiểu UserModel trước khi ép kiểu
            if (accountObj instanceof UserModel) { 
                user = (UserModel) accountObj;
            }
        }

        // 3. Logic kiểm tra quyền hạn
        // Giả sử roleId = 1 là quyền Admin
        if (user != null && user.getRoleid() == 1) {
            // Người dùng là Admin: Cho phép đi tiếp
            chain.doFilter(request, response);
        } else {
           
            String contextPath = req.getContextPath(); 
            resp.sendRedirect(contextPath + "/logout"); // Giống code gốc
        }
    }

    // Phương thức này có thể bỏ qua nếu không cần dọn dẹp
    @Override
    public void destroy() {
        // Dọn dẹp (nếu cần)
    }
}