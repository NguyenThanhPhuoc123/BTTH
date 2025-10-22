package com.demo.controllers.admin;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;

import com.demo.entity.Category;
import com.demo.entity.Video;
import com.demo.service.ICategoryService;
import com.demo.service.IVideoService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.service.impl.VideoServiceImpl;
import com.demo.util.Constant;
import com.demo.util.UploadUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@MultipartConfig
@WebServlet(urlPatterns = { "/admin/video", "/admin/video/create", "/admin/video/update", 
        "/admin/video/edit", "/admin/video/delete" })
public class VideoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IVideoService videoService = new VideoServiceImpl();
    private ICategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        switch (path) {
            case "/admin/video/create":
                doGetCreate(req, resp);
                break;
            case "/admin/video/edit":
                doGetEdit(req, resp);
                break;
            case "/admin/video/delete":
                doGetDelete(req, resp);
                break;
            default: // Handles "/admin/video"
                doGetList(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        switch (path) {
            case "/admin/video/create":
                doPostCreate(req, resp);
                break;
            case "/admin/video/update":
                doPostUpdate(req, resp);
                break;
        }
    }

    private void doGetList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        findAll(req);
        req.getRequestDispatcher("/views/admin/video/list.jsp").forward(req, resp);
    }

    private void doGetCreate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        loadCategories(req);
        req.setAttribute("video", new Video()); // Pass an empty video object
        req.getRequestDispatcher("/views/admin/video/edit.jsp").forward(req, resp);
    }
    
    private void doGetEdit(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        edit(req);
        loadCategories(req);
        req.getRequestDispatcher("/views/admin/video/edit.jsp").forward(req, resp);
    }

    private void doGetDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        delete(req);
        resp.sendRedirect(req.getContextPath() + "/admin/video");
    }

    private void doPostCreate(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        insert(req);
        resp.sendRedirect(req.getContextPath() + "/admin/video");
    }
    
    private void doPostUpdate(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        update(req);
        resp.sendRedirect(req.getContextPath() + "/admin/video");
    }

    private void findAll(HttpServletRequest req) {
        try {
            List<Video> videos = videoService.findAll();
            req.setAttribute("videos", videos);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }
    
    private void edit(HttpServletRequest req) {
        try {
            String videoId = req.getParameter("videoId");
            Video video = videoService.findById(videoId);
            req.setAttribute("video", video);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi: " + e.getMessage());
        }
    }
    
    private void delete(HttpServletRequest req) {
        try {
            String videoId = req.getParameter("videoId");
            videoService.delete(videoId);
            // Sửa lại: Dùng session scope để message không bị mất sau khi redirect
            req.getSession().setAttribute("message", "Xóa video thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            // Sửa lại: Dùng session scope để error không bị mất sau khi redirect
            req.getSession().setAttribute("error", "Lỗi khi xóa video: " + e.getMessage());
        }
    }
    
    private void insert(HttpServletRequest req) {
        try {
            req.setCharacterEncoding("UTF-8");
            Video video = new Video();
            BeanUtils.populate(video, req.getParameterMap());
            
            Category category = categoryService.findById(Integer.parseInt(req.getParameter("categoryId")));
            video.setCategory(category);
            
            String uploadDir = Constant.DIR + File.separator + "video";
            String fileName = video.getVideoId() + System.currentTimeMillis();
            video.setPoster(UploadUtils.processUpload("poster", req, uploadDir, fileName));
            
            videoService.insert(video);
            req.getSession().setAttribute("message", "Thêm video thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("error", "Lỗi khi thêm video: " + e.getMessage());
        }
    }

    private void update(HttpServletRequest req) {
        try {
            req.setCharacterEncoding("UTF-8");
            Video video = new Video();
            BeanUtils.populate(video, req.getParameterMap());
            
            Category category = categoryService.findById(Integer.parseInt(req.getParameter("categoryId")));
            video.setCategory(category);
            
            Video oldVideo = videoService.findById(video.getVideoId());
            if (req.getPart("poster").getSize() == 0) {
                video.setPoster(oldVideo.getPoster());
            } else {
                String uploadDir = Constant.DIR + File.separator + "video";
                if (oldVideo.getPoster() != null && !oldVideo.getPoster().isEmpty()) {
                    File oldFile = new File(uploadDir, oldVideo.getPoster());
                    if (oldFile.exists()) {
                        oldFile.delete();
                    }
                }
                String fileName = video.getVideoId() + System.currentTimeMillis();
                video.setPoster(UploadUtils.processUpload("poster", req, uploadDir, fileName));
            }
            
            videoService.update(video);
            req.getSession().setAttribute("message", "Cập nhật video thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("error", "Lỗi khi cập nhật video: " + e.getMessage());
        }
    }
    
    private void loadCategories(HttpServletRequest req) {
        List<Category> categories = categoryService.findAll();
        req.setAttribute("categories", categories);
    }
}

