<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %> 

<style>
    /* CSS TÙY CHỈNH CHO GIAO DIỆN */
    .table-responsive-custom {
        margin-top: 20px;
        box-shadow: 0 4px 8px rgba(0,0,0,0.1); /* Tạo bóng đổ nhẹ cho bảng */
        border-radius: 8px; /* Bo góc bảng */
        overflow: hidden; /* Quan trọng để bo góc và bóng đổ hoạt động */
    }
    .table-category thead {
        background-color: #3f51b5; /* Màu nền đầu bảng (Xanh Tím) */
        color: white; /* Chữ màu trắng */
    }
    .table-category tbody tr:hover {
        background-color: #f5f5f5; /* Hiệu ứng hover khi rê chuột */
    }
    .img-thumb {
        width: 100px; /* Giảm kích thước ảnh hiển thị */
        height: 70px;
        object-fit: cover; /* Đảm bảo ảnh không bị méo */
        border-radius: 4px; /* Bo góc ảnh */
        border: 1px solid #ddd;
    }
    .action-links a {
        margin: 0 5px;
        text-decoration: none;
        font-weight: 600;
        transition: color 0.2s;
    }
    .action-links .edit-link { color: #28a745; } /* Màu xanh lá cho Sửa */
    .action-links .delete-link { color: #dc3545; } /* Màu đỏ cho Xóa */
</style>

<div class="container-fluid">
    
    <%-- NÚT THÊM DANH MỤC --%>
    <p>
        <a href="<c:url value='/admin/category/add'/>" class="btn btn-success" style="font-weight: bold; padding: 8px 15px;">
            <i class="fas fa-plus"></i> Thêm danh mục mới
        </a>
    </p>

    <%-- KHUNG CHỨA BẢNG VỚI HIỆU ỨNG --%>
    <div class="table-responsive-custom">
        <table class="table table-bordered table-striped table-category">
            <thead>
                <tr>
                    <th style="width: 5%;">STT</th>
                    <th style="width: 15%; text-align: center;">Hình ảnh</th>
                    <th style="width: 40%;">Tên danh mục</th>
                    <th style="width: 20%;">Giá tiền</th>  
                    <th style="width: 20%; text-align: center;">Hành động</th> 
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${cateList}" var="cate" varStatus="STT">
                    <tr>
                        <td class="align-middle">${STT.index + 1}</td>
                        <td class="text-center align-middle">
                            <c:url value="/image" var="imgUrl">
                                 <c:param name="fname" value="${cate.icons}"/>
                            </c:url>
                            <%-- Giảm kích thước và thêm class style --%>
                            <img class="img-thumb" src="${imgUrl}" alt="${cate.cateName}" />
                        </td>
                        <td class="align-middle" style="font-weight: 500;">${cate.cateName}</td>
                        
                        <td class="align-middle" style="color: #007bff; font-weight: bold;">
                            <%-- HIỂN THỊ GIÁ TIỀN --%>
                            <fmt:formatNumber value="${cate.price}" type="currency" currencySymbol="VNĐ" minFractionDigits="0"/>
                        </td>
                        
                        <td class="text-center align-middle action-links">
                            <%-- URL Sửa --%>
                            <c:url value="/admin/category/edit" var="editUrl">
                                <c:param name="id" value="${cate.cateId}"/>
                            </c:url>
                            <a href="${editUrl}" class="edit-link">Sửa</a> 
                            
                            <%-- URL Xóa --%>
                            <c:url value="/admin/category/delete" var="deleteUrl">
                                <c:param name="id" value="${cate.cateId}"/>
                            </c:url>
                            <a href="${deleteUrl}" onclick="return confirm('Bạn có chắc chắn muốn xóa danh mục ${cate.cateName}?')" class="delete-link">Xóa</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>