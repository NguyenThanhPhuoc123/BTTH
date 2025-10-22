<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng nhập Hệ thống</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f8f9fa; /* Nền xám nhạt */
        display: flex;
        justify-content: center; /* Căn giữa theo chiều ngang */
        align-items: center; /* Căn giữa theo chiều dọc */
        min-height: 100vh; /* Chiếm trọn chiều cao màn hình */
        margin: 0;
    }
    
    /* 1. KHỐI FORM CONTAINER */
    .login-container {
        background-color: white;
        padding: 40px;
        border-radius: 8px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15); /* Bóng đổ đẹp hơn */
        width: 100%;
        max-width: 400px; /* Giới hạn chiều rộng của form */
        text-align: center;
    }

    h1 {
        color: #007bff; /* Màu xanh dương cho tiêu đề */
        margin-bottom: 30px;
        font-weight: 600;
    }

    /* 2. STYLE CHO CÁC INPUT */
    .form-group {
        margin-bottom: 20px;
        text-align: left;
    }
    .form-group label {
        display: block;
        margin-bottom: 5px;
        font-weight: 500;
        color: #343a40;
    }
    .form-group input[type="text"],
    .form-group input[type="password"] {
        width: 100%;
        padding: 10px;
        border: 1px solid #ced4da;
        border-radius: 4px;
        box-sizing: border-box; /* Quan trọng để padding không làm tăng chiều rộng */
        transition: border-color 0.3s;
    }
    .form-group input:focus {
        border-color: #007bff;
        outline: none; /* Bỏ viền xanh khi focus mặc định */
        box-shadow: 0 0 5px rgba(0, 123, 255, 0.25);
    }

    /* 3. STYLE CHO NÚT LOGIN */
    .btn-login {
        width: 100%;
        padding: 12px;
        background-color: #28a745; /* Màu xanh lá nổi bật */
        color: white;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-size: 1.1em;
        font-weight: bold;
        transition: background-color 0.3s;
    }
    .btn-login:hover {
        background-color: #1e7e34;
    }
</style>
</head>
<body>

<div class="login-container">
    <h1>Đăng nhập</h1>
    
    <%-- Form cũ của bạn được bọc trong các div có class form-group --%>
    <form action="login" method="post"> <%-- Đảm bảo action="login" đúng với Servlet của bạn --%>
        
        <div class="form-group">
            <label for="username">Tài khoản</label>
            <input type="text" id="username" name="username" required>
        </div>
        
        <div class="form-group">
            <label for="password">Mật khẩu</label>
            <input type="password" id="password" name="password" required>
        </div>
        
        <button type="submit" class="btn-login">Login</button>
        
    </form>
    
    <p style="margin-top: 20px; font-size: 0.9em;">
        Bạn chưa có tài khoản? <a href="register" style="color: #007bff; text-decoration: none;">Đăng ký ngay</a>
    </p>
</div>

</body>
</html>