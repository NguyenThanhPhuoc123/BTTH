package com.demo.controllers.admin;

import java.io.File;
import java.io.IOException;

import com.demo.models.Category;
import com.demo.services.CategoryService;
import com.demo.services.impl.CategoryServiceImpl;
import com.demo.utils.Constant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet(urlPatterns = "/admin/category/add")
@MultipartConfig
public class CategoryAddController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/add-category.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/add-category.jsp");

        try {
            // 1. Lấy trường Tên Danh mục
            String cateName = req.getParameter("cate_name");
            
            Category category = new Category();
            category.setCateName(cateName);
            
            // 2. Lấy file
            Part filePart = req.getPart("icons");
            
            // 3. Xử lý file nếu có
            if (filePart != null && filePart.getSize() > 0) {
                
                String uploadPath = Constant.DIR;
                
                // Tạo thư mục nếu nó chưa tồn tại
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs(); 
                }

                String originalFileName = filePart.getSubmittedFileName();
                String newFileName = System.currentTimeMillis() + "_" + originalFileName;

                // Ghi file
                filePart.write(uploadPath + File.separator + newFileName);
                
                category.setIcons(newFileName);
            }
            
            // 4. Gọi DAO/Service
            cateService.insert(category);
            resp.sendRedirect(req.getContextPath() + "/admin/category/list");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi hệ thống khi thêm danh mục: " + e.getMessage());
            dispatcher.forward(req, resp);
        }
    }
}