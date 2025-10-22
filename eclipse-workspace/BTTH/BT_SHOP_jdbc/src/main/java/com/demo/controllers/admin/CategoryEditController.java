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

@WebServlet(urlPatterns = "/admin/category/edit")
@MultipartConfig
public class CategoryEditController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id"); // Đổi tên biến để rõ ràng hơn

        // >>> PHẦN SỬA LỖI NumberFormatException TẠI ĐÂY <<<
        if (idParam != null && !idParam.trim().isEmpty()) {
            try {
                int categoryId = Integer.parseInt(idParam.trim());
                Category category = cateService.get(categoryId);
                
                if (category != null) {
                    req.setAttribute("category", category);
                    RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/edit-category.jsp"); 
                    dispatcher.forward(req, resp);
                } else {
                    // Xử lý nếu ID hợp lệ nhưng không tìm thấy danh mục trong DB
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy danh mục có ID: " + categoryId);
                }
                
            } catch (NumberFormatException e) {
                // Xử lý lỗi nếu tham số 'id' không phải là số
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID danh mục không hợp lệ.");
            }
        } else {
            // Xử lý lỗi nếu tham số 'id' bị thiếu (null)
            resp.sendRedirect(req.getContextPath() + "/admin/category/list?error=missing_id");
            // Hoặc: resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu tham số ID danh mục.");
        }
    }
// ---------------------------------------------------------------------------------------
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        Category category = new Category();
        int cateId = 0;
        
        try {
            // 1. LẤY VÀ KIỂM TRA ID (Phải là "cate_id" từ form ẩn)
            String cateIdStr = req.getParameter("cate_id");
            if (cateIdStr == null || cateIdStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Mã danh mục (cate_id) bị thiếu từ form.");
            }
            // Đảm bảo trim() trước khi parse
            cateId = Integer.parseInt(cateIdStr.trim());

            String cateName = req.getParameter("cate_name");
            
            // 2. LẤY VÀ CHUYỂN ĐỔI GIÁ TIỀN (Phải là "price" từ input)
            double price = 0.0;
            String priceStr = req.getParameter("price");

            if (priceStr != null && !priceStr.trim().isEmpty()) {
                // Đảm bảo trim() trước khi parse
                price = Double.parseDouble(priceStr.trim());
            }
            
            // 3. Set các giá trị mới vào đối tượng category
            category.setCateId(cateId);
            category.setCateName(cateName);
            category.setPrice(price); 

            // 4. Xử lý file upload (icons)
            Part filePart = req.getPart("icons");
            
            if (filePart != null && filePart.getSize() > 0 && filePart.getSubmittedFileName() != null && !filePart.getSubmittedFileName().isEmpty()) {
                String originalFileName = filePart.getSubmittedFileName();
                // Tên file mới nên dùng cateId để dễ quản lý, thay vì chỉ System.currentTimeMillis()
                String newFileName = "category_" + cateId + "_" + System.currentTimeMillis() + "_" + originalFileName;
                String uploadPath = Constant.DIR;
                
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs(); 
                }
                filePart.write(new File(uploadPath, newFileName).getAbsolutePath());
                category.setIcons(newFileName);
            } else {
                 // Nếu không upload file mới, phải lấy lại tên file cũ từ DB
                 Category oldCategory = cateService.get(cateId);
                 if (oldCategory != null) {
                    category.setIcons(oldCategory.getIcons());
                 }
                 // Cần xử lý trường hợp oldCategory là null (ID không hợp lệ)
            }
            
            // 5. Gọi service để cập nhật
            cateService.edit(category);
            
            resp.sendRedirect(req.getContextPath() + "/admin/category/list?success=updated");

        } catch (NumberFormatException e) {
            // Xử lý lỗi khi parse ID hoặc Price
            e.printStackTrace();
            req.setAttribute("errorMessage", "Lỗi: Dữ liệu ID hoặc Giá tiền không phải là số hợp lệ.");
            category.setCateId(cateId); 
            req.setAttribute("category", category);
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/edit-category.jsp");
            dispatcher.forward(req, resp);
        
        } catch (IllegalArgumentException e) {
             // Lỗi nếu ID bị thiếu (null)
            req.setAttribute("errorMessage", "Lỗi dữ liệu: " + e.getMessage());
            req.setAttribute("category", category); 
            RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/edit-category.jsp");
            dispatcher.forward(req, resp);
            
        } catch (Exception e) {
            e.printStackTrace();
            // Đảm bảo thông báo lỗi không hiển thị thông tin nhạy cảm của Exception cho người dùng
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi hệ thống khi cập nhật danh mục.");
        }
    }
}