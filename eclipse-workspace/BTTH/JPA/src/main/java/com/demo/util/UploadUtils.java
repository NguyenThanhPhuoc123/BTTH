package com.demo.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.io.FilenameUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

public class UploadUtils {
    public static String processUpload(String fieldName, HttpServletRequest req, String storeFolder, String storeFilename) throws IOException, ServletException {
        Part filePart = req.getPart(fieldName);
        if (filePart == null || filePart.getSize() == 0) {
            return ""; // Không có file nào được upload
        }
        
        // Nếu không có tên file lưu trữ được chỉ định, lấy tên gốc
        if (storeFilename == null) {
            storeFilename = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        } else {
            // Nếu có tên file, thêm phần mở rộng của file gốc vào
            String originalFilename = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String extension = FilenameUtils.getExtension(originalFilename);
            if (extension != null && !extension.isEmpty()) {
                storeFilename += "." + extension;
            }
        }
        
        // Tạo đường dẫn tuyệt đối đến thư mục lưu trữ
        Path uploadPath = Paths.get(storeFolder);
        
        // Kiểm tra và tạo thư mục nếu nó không tồn tại
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Ghi file vào đường dẫn cuối cùng
        filePart.write(Paths.get(uploadPath.toString(), storeFilename).toString());
        
        return storeFilename;
    }
}

