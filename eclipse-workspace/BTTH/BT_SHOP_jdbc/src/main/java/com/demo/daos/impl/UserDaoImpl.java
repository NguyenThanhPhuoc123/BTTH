package com.demo.daos.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import com.demo.configs.DBConnect;
import com.demo.daos.UserDao;
import com.demo.models.UserModel;

public class UserDaoImpl implements UserDao {
    
    // Phương thức ánh xạ (giữ nguyên, giả định không lỗi)
    private UserModel mapResultSetToUserModel(ResultSet rs) throws SQLException {
        UserModel user = new UserModel();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setFullname(rs.getString("fullname"));
        user.setPassword(rs.getString("password"));
        user.setAvatar(rs.getString("avatar"));
        
        try { user.setRoleid(rs.getInt("roleid")); } 
        catch (SQLException ignored) { user.setRoleid(rs.getInt("RoleID")); } 

        try { user.setPhone(rs.getString("phone")); } 
        catch (SQLException ignored) { user.setPhone(rs.getString("Phone")); } 

        try { user.setCreatedDate(rs.getDate("createdDate")); }
        catch (SQLException ignored) { user.setCreatedDate(rs.getDate("CreatedDate")); } 
        
        return user; 
    }

    @Override
    public UserModel findByUserName(String username) {
        String sql = "SELECT * FROM [dbo].[Users] WHERE LOWER(username) = LOWER(?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username.trim()); 
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSetToUserModel(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error in UserDaoImpl.findByUserName (SQL error): " + e.getMessage());
            e.printStackTrace();
        } 
        return null; 
    }
    
    @Override 
    public UserModel findByEmail(String email) {
        String sql = "SELECT * FROM [dbo].[Users] WHERE LOWER(email) = LOWER(?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email.trim()); 
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSetToUserModel(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error in UserDaoImpl.findByEmail (SQL error): " + e.getMessage());
            e.printStackTrace();
        }
        return null; 
    }
    
    /**
     * KHẮC PHỤC LỖI CUỐI CÙNG: Áp dụng kiểm tra null ngay trước PreparedStatement
     */
    @Override
    public void insert(UserModel user) {
        // Cột SQL:    (1)    (2)        (3)       (4)        (5)      (6)      (7)       (8)
        String sql = "INSERT INTO [dbo].[Users] (email, username, fullname, password, avatar, roleid, phone, createdDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Dòng DEBUG quan trọng: Kiểm tra giá trị username cuối cùng
            System.out.println("DEBUG DAO: Final Username value: '" + user.getUsername() + "'");

            // THỨ TỰ THAM SỐ PHẢI KHỚP TUYỆT ĐỐI VỚI CÂU LỆNH SQL
            
            // Tham số 1: email
            ps.setString(1, user.getEmail() != null ? user.getEmail() : "");
            
            // Tham số 2: username (Lỗi gốc nằm tại đây. Dùng toán tử 3 ngôi để gửi "" thay vì NULL)
            ps.setString(2, user.getUsername() != null ? user.getUsername() : ""); 
            
            // Tham số 3: fullname
            ps.setString(3, user.getFullname() != null ? user.getFullname() : "");
            
            // Tham số 4: password
            ps.setString(4, user.getPassword() != null ? user.getPassword() : "");
            
            // Tham số 5: avatar
            ps.setString(5, user.getAvatar() != null ? user.getAvatar() : "");
            
            // Tham số 6: roleid
            ps.setInt(6, user.getRoleid());
            
            // Tham số 7: phone
            ps.setString(7, user.getPhone() != null ? user.getPhone() : "");
            
            // Tham số 8: createdDate (Lỗi kiểu dữ liệu đã sửa)
            Date utilDate = user.getCreatedDate() != null ? user.getCreatedDate() : new Date(System.currentTimeMillis());
            ps.setDate(8, new java.sql.Date(utilDate.getTime()));
            
            ps.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("FATAL SQL ERROR: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("SQL Error during user insert: " + e.getMessage(), e); 
        } catch (Exception e) {
            System.err.println("GENERAL ERROR: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("General Error during user insert: " + e.getMessage(), e); 
        }
    }
    
    @Override
    public boolean checkExistEmail(String email) {
        String sql = "SELECT id FROM [dbo].[Users] WHERE email = ?";
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error checking existing email: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean checkExistUsername(String username) {
        String sql = "SELECT id FROM [dbo].[Users] WHERE username = ?";
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error checking existing username: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean checkExistPhone(String phone) {
        String sql = "SELECT id FROM [dbo].[Users] WHERE phone = ?";
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error checking existing phone: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}