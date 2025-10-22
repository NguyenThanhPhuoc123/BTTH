package com.demo.controllers.admin;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;

import com.demo.entity.Category;
import com.demo.service.ICategoryService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.util.Constant;
import com.demo.util.UploadUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@MultipartConfig
@WebServlet(urlPatterns = { "/admin/category", "/admin/category/create", "/admin/category/update",
        "/admin/category/edit", "/admin/category/delete", "/admin/category/reset" })
public class CategoryController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ICategoryService categoryService = new CategoryServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = request.getRequestURL().toString();
        
        if (url.contains("edit")) {
            edit(request, response);
        } else if (url.contains("delete")) {
            delete(request, response);
            request.setAttribute("category", new Category());
        } else if (url.contains("reset")) {
            request.setAttribute("category", new Category());
        }

        findAll(request, response);
        request.getRequestDispatcher("/views/admin/category/list.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = request.getRequestURL().toString();
        if (url.contains("create")) {
            insert(request, response);
        } else if (url.contains("update")) {
            update(request, response);
        }
        
        findAll(request, response);
        request.getRequestDispatcher("/views/admin/category/list.jsp").forward(request, response);
    }

    protected void insert(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");
            Category category = new Category();
            BeanUtils.populate(category, request.getParameterMap());
            
            // Sửa lại đường dẫn thư mục upload
            String uploadDir = Constant.DIR + File.separator + "category";
            String fileName = category.getCode() + System.currentTimeMillis();
            category.setImages(UploadUtils.processUpload("images", request, uploadDir, fileName));
            
            categoryService.insert(category);
            request.setAttribute("message", "Đã thêm thành công");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }

    protected void update(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");
            Category category = new Category();
            BeanUtils.populate(category, request.getParameterMap());
            
            Category oldCate = categoryService.findById(category.getId());
            
            if (request.getPart("images").getSize() == 0) {
                category.setImages(oldCate.getImages());
            } else {
                // Sửa lại đường dẫn thư mục upload
                String uploadDir = Constant.DIR + File.separator + "category";
                if (oldCate.getImages() != null && !oldCate.getImages().isEmpty()) {
                    File oldFile = new File(uploadDir, oldCate.getImages());
                    if (oldFile.exists()) {
                        oldFile.delete();
                    }
                }
                String fileName = category.getCode() + System.currentTimeMillis();
                category.setImages(UploadUtils.processUpload("images", request, uploadDir, fileName));
            }
            
            categoryService.update(category);
            request.setAttribute("message", "Cập nhật thành công!");
            request.setAttribute("category", category);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }

    protected void findAll(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Category> list = categoryService.findAll();
            request.setAttribute("categorys", list);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }

    protected void edit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String categoryId = request.getParameter("id");
            Category category = categoryService.findById(Integer.parseInt(categoryId));
            request.setAttribute("category", category);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }

    protected void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String categoryId = request.getParameter("id");
            categoryService.delete(Integer.parseInt(categoryId));
            request.setAttribute("message", "Đã xóa thành công");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }
}

