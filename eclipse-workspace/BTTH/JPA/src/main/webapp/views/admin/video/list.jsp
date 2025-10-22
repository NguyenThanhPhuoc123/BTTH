<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container mt-4">
    <h3>Quản Lý Video</h3>
    <hr>
    <a href="<c:url value='/admin/video/create'/>" class="btn btn-primary mb-3">Thêm Video Mới</a>
    
    <c:if test="${not empty sessionScope.message}">
        <div class="alert alert-success">${sessionScope.message}</div>
        <c:remove var="message" scope="session" />
    </c:if>
    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-danger">${sessionScope.error}</div>
        <c:remove var="error" scope="session" />
    </c:if>

    <table class="table table-bordered table-hover">
        <thead>
            <tr>
                <th>Poster</th>
                <th>Video ID</th>
                <th>Tiêu đề</th>
                <th>Lượt xem</th>
                <th>Danh mục</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${videos}" var="video">
                <tr>
                    <td>
                        <c:url value="/image?fname=video/${not empty video.poster ? video.poster : 'default.png'}" var="imgUrl"></c:url>
                        <img width="100px" class="img-thumbnail" src="${imgUrl}">
                    </td>
                    <td>${video.videoId}</td>
                    <td>${video.title}</td>
                    <td>${video.views}</td>
                    <td>${video.category.name}</td>
                    <td>${video.active ? 'Hoạt động' : 'Khóa'}</td>
                    <td>
                        <a href="<c:url value='/admin/video/edit?videoId=${video.videoId}'/>" class="btn btn-sm btn-warning">Sửa</a>
                        <a href="<c:url value='/admin/video/delete?videoId=${video.videoId}'/>" class="btn btn-sm btn-danger">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

