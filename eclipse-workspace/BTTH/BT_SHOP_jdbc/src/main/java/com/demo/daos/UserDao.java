package com.demo.daos;

import com.demo.models.UserModel;

public interface UserDao {
	
	UserModel findByUserName(String username);

    // Bắt buộc phải có để giải quyết lỗi biên dịch 500 trước đó
    UserModel findByEmail(String email); 

	void insert(UserModel user);

    // Các hàm kiểm tra tồn tại (Giữ nguyên theo cấu trúc code cũ của bạn)
	boolean checkExistEmail(String email);
    
	boolean checkExistUsername(String username);
    
	boolean checkExistPhone(String phone);

}