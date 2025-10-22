<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header style="background-color: #007bff; color: white; padding: 15px 25px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center;">
    <div style="font-size: 1.5em; font-weight: bold;">Tên Dự Án (Header Chung)</div>
    <nav style="font-size: 1em;">
        <a href="${pageContext.request.contextPath}/" style="color: white; margin-left: 15px; text-decoration: none;">Trang Chủ</a>
        <a href="${pageContext.request.contextPath}/contact" style="color: white; margin-left: 15px; text-decoration: none;">Liên Hệ</a>
        
        <%-- Ví dụ các link Login/Logout: --%>
        <c:choose>
            <c:when test="${sessionScope.account == null}">
                <a href="${pageContext.request.contextPath}/login" style="color: white; margin-left: 15px; text-decoration: none;">Đăng nhập</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/logout" style="color: white; margin-left: 15px; text-decoration: none;">Đăng Xuất</a>
            </c:otherwise>
        </c:choose>
    </nav>
</header>