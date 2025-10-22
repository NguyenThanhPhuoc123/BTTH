package com.demo.controllers;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.dao.impl.VideoDao;
import com.demo.entity.Category;
import com.demo.entity.Video;
import com.demo.service.ICategoryService;
import com.demo.service.impl.CategoryServiceImpl;

@WebServlet(urlPatterns = {"/home", ""})
public class HomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ICategoryService categoryService = new CategoryServiceImpl();
    private VideoDao videoDao = new VideoDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Lấy tất cả video
            List<Video> listVideos = videoDao.findAll();
            req.setAttribute("videos", listVideos);
            
            // Lấy tất cả category
            List<Category> listCategories = categoryService.findAll();
            req.setAttribute("categorys", listCategories);
            
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi: " + e.getMessage());
        }
        
        RequestDispatcher rq = req.getRequestDispatcher("/views/web/home.jsp");
        rq.forward(req, resp);
    }
}
