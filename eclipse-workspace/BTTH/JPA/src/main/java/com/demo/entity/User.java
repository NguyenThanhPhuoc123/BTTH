package com.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Users")
public class User {

    @Id
    @Column(name = "Username")
    private String username;

    @Column(name = "Password")
    private String password;

    @Column(name = "Email")
    private String email;

    @Column(name = "Fullname", columnDefinition = "NVARCHAR(255)")
    private String fullname;

    @Column(name = "Admin")
    private boolean admin = false; // Mặc định là false (user thường)

	public Object getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	public boolean isAdmin() {
		// TODO Auto-generated method stub
		return false;
	}

    // ĐÃ XÓA CÁC HÀM GETTER VIẾT THỦ CÔNG KHÔNG CHÍNH XÁC.
    // LOMBOK (@Data) SẼ TỰ ĐỘNG TẠO HÀM getPassword() VÀ isAdmin() ĐÚNG.

    /*
    ĐOẠN CODE BỊ LỖI ĐÃ BỊ XÓA:
    
	public Object getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	public boolean isAdmin() {
		// TODO Auto-generated method stub
		return false;
	}
    */
}