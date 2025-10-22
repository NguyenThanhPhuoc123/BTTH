package com.demo.controllers;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.IOUtils; 

import com.demo.utils.Constant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/image")
public class DownloadImageController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fileName = req.getParameter("fname");

        if (fileName == null || fileName.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing file name parameter.");
            return;
        }

        File file = new File(Constant.DIR + File.separator + fileName);
        
        // 1. KIỂM TRA FILE CÓ TỒN TẠI KHÔNG
        if (!file.exists() || !file.isFile()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Image not found: " + fileName);
            return;
        }

        // 2. THIẾT LẬP MIME TYPE ĐỘNG
        String mimeType = getServletContext().getMimeType(file.getAbsolutePath());
        if (mimeType == null) {
            mimeType = "image/jpeg"; 
        }
        
        resp.setContentType(mimeType);
        resp.setContentLength((int) file.length());
        
        // 3. Đọc file và ghi ra response
        try (FileInputStream in = new FileInputStream(file)) {
            IOUtils.copy(in, resp.getOutputStream());
        } catch (IOException e) {
            System.err.println("ERROR serving image: " + fileName + ". " + e.getMessage());
        }
    }
}