package com.demo.services.impl;

import java.util.Date; 

import com.demo.daos.UserDao;
import com.demo.daos.impl.UserDaoImpl;
import com.demo.models.UserModel;
import com.demo.services.UserService;

public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    
    public UserServiceImpl() {
        this.userDao = new UserDaoImpl();
    }

    // --- Phương thức login, findByUserName, insert giữ nguyên (giả sử đúng) ---
    @Override
    public UserModel login(String username, String password) {
        UserModel user = this.userDao.findByUserName(username); 
        if (user != null) {
            String dbPassword = user.getPassword() != null ? user.getPassword().trim() : "";
            String inputPassword = password.trim();
            if (dbPassword.equals(inputPassword)) { 
                System.out.println("LOG: Login successful for user: " + username);
                return user; 
            }
        }
        System.err.println("LOG: Login failed. User " + username + 
                           (user == null ? " not found in DB." : " found, but password mismatch."));
        return null; 
    }

    @Override
    public UserModel findByUserName(String username) {
        return this.userDao.findByUserName(username);
    }

    @Override
    public void insert(UserModel user) {
        this.userDao.insert(user);
    }
    
    /**
     * SỬA LỖI: Khắc phục lỗi biên dịch setCreatedDate (Type Mismatch)
     * và triển khai logic đăng ký.
     */
    @Override
    public boolean register(String email, String password, String username, String fullname, String phone) {
        try {
            // 1. Tạo đối tượng UserModel
            UserModel user = new UserModel();
            user.setEmail(email);
            user.setPassword(password); 
            user.setUserName(username);
            
            // Dòng này cần phải khớp với tên phương thức trong UserModel (ví dụ: setFullname)
            user.setFullname(fullname); 
            
            user.setPhone(phone);
            
            // Thiết lập giá trị mặc định cho các cột NOT NULL
            user.setAvatar("");      
            user.setRoleid(2);       
            
            // DÒNG ĐÃ SỬA LỖI: Ép kiểu java.util.Date sang java.sql.Date
            // Lỗi: The method setCreatedDate(java.sql.Date) is not applicable for the arguments (java.util.Date)
            user.setCreatedDate(new java.sql.Date(System.currentTimeMillis()));
            
            // 2. Gọi hàm insert từ DAO
            this.userDao.insert(user);
            System.out.println("LOG: User registered successfully: " + username);
            return true; 
            
        } catch (Exception e) {
            System.err.println("ERROR during user registration for " + username + ": " + e.getMessage());
            e.printStackTrace();
            return false; 
        }
    }
    
    // --- Các hàm kiểm tra tồn tại (Giữ nguyên) ---
    @Override
    public boolean checkExistEmail(String email) {
        return this.userDao.checkExistEmail(email);
    }

    @Override
    public boolean checkExistUsername(String username) {
        return this.userDao.checkExistUsername(username);
    }

    @Override
    public boolean checkExistPhone(String phone) {
        return this.userDao.checkExistPhone(phone);
    }
}