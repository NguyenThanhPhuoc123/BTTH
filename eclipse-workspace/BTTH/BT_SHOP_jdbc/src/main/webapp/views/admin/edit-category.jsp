<form action="<c:url value='/admin/category/edit'/>" method="post" enctype="multipart/form-data">
    
    <%-- 1. ID ẩn (BẮT BUỘC KHÔNG THỂ THIẾU) --%>
    <input type="hidden" name="cate_id" value="${category.cateId}"> 
    
    <%-- 2. Tên danh mục --%>
    <input type="text" name="cate_name" value="${category.cateName}" required>

    <%-- 3. Giá tiền (Kiểm tra lại name="price") --%>
    <input type="number" step="0.01" name="price" value="${category.price}" required> 
    
    <%-- 4. Icons/Hình ảnh (Kiểm tra lại name="icons") --%>
    <input type="file" name="icons">
    
    <button type="submit">Lưu thay đổi</button>
</form>