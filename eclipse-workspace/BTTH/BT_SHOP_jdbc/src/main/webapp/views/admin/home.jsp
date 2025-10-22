<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Header Navigation</title>
<style>
    /* 1. CONTAINER CHÍNH (HEADER) */
    .admin-header {
        background-color: #343a40; /* Nền tối, phổ biến trong giao diện Admin */
        color: white;
        padding: 10px 20px;
        box-shadow: 0 2px 5px rgba(0,0,0,0.2);
        display: flex; /* Bật Flexbox */
        justify-content: space-between; /* Đẩy hai khối sang hai bên */
        align-items: center; /* Căn giữa theo chiều dọc */
    }
    
    /* 2. KHỐI TRÁI VÀ KHỐI PHẢI */
    .nav-left, .nav-right {
        display: flex;
        align-items: center;
        list-style: none; /* Bỏ dấu chấm tròn */
        margin: 0;
        padding: 0;
    }
    
    /* 3. STYLE CHO CÁC MỤC (LINKS) */
    .nav-item {
        margin-left: 20px;
    }
    .nav-item a {
        color: #ffffff; /* Màu chữ trắng */
        text-decoration: none;
        padding: 5px 10px;
        border-radius: 4px;
        transition: background-color 0.3s;
        font-weight: 500;
    }
    .nav-item a:hover {
        background-color: #007bff; /* Hiệu ứng hover màu xanh */
    }
    .separator {
        color: #6c757d; /* Màu xám cho dấu phân cách */
        margin: 0 5px;
    }
    .user-info {
        font-weight: bold;
        color: #ffc107; /* Tên người dùng màu vàng nổi bật */
    }
</style>
</head>
<body>
    <%-- 🌟 TẠO ĐƯỜNG DẪN CHUẨN ĐẾN TRANG DANH SÁCH DANH MỤC --%>
    <c:url value="/admin/category/list" var="categoryListUrl"/>
    <c:url value="/login" var="loginUrl"/>
    <c:url value="/register" var="registerUrl"/>
    <c:url value="/logout" var="logoutUrl"/>
    <c:url value="/member/myaccount" var="myAccountUrl"/>

<header class="admin-header">

    <nav class="nav-left">
        <div style="font-size: 1.2em; font-weight: bold;">ADMIN PANEL</div>
    </nav>

    <nav class="nav-right">
        <ul class="nav-right">
            <%-- MỤC DANH SÁCH DANH MỤC --%>
            <li class="nav-item">
                <a href="${categoryListUrl}">Danh sách danh mục</a>
            </li>

            <c:choose>
                <c:when test="${sessionScope.account == null}">
                    <%-- HIỂN THỊ KHI CHƯA ĐĂNG NHẬP --%>
                    <li class="nav-item">
                        <a href="${loginUrl}">Đăng nhập</a>
                        <span class="separator">|</span>
                        <a href="${registerUrl}">Đăng ký</a>
                    </li>
                </c:when>
                <c:otherwise>
                    <%-- HIỂN THỊ KHI ĐÃ ĐĂNG NHẬP --%>
                    <li class="nav-item">
                        <span class="user-info">
                            <a href="${myAccountUrl}" class="user-info-link">${sessionScope.account.fullname}</a>
                        </span>
                        <span class="separator">|</span>
                        <a href="${logoutUrl}">Đăng Xuất</a>
                    </li>
                </c:otherwise>
            </c:choose>
            
            <%-- MỤC TÌM KIẾM (Nếu có) --%>
            <li class="nav-item">
                <i class="search fa fa-search search-button"></i>
            </li>
        </ul>
    </nav>
</header>

</body>
</html>