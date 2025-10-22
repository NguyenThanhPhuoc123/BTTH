package com.demo.configs;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConfig {

    private static EntityManagerFactory factory;

    /**
     * Lấy một EntityManager để tương tác với cơ sở dữ liệu.
     * Sử dụng mẫu Singleton để đảm bảo EntityManagerFactory chỉ được tạo một lần duy nhất.
     * Đơn vị duy trì đã được đổi tên để phù hợp với cấu hình SQL Server (ví dụ: "my-sqlserver-pu").
     * @return một instance của EntityManager.
     */
    public static EntityManager getEntityManager() {
        // Kiểm tra xem factory đã được khởi tạo hoặc đã bị đóng chưa
        if (factory == null || !factory.isOpen()) {
            // Thay đổi "my-mysql-pu" thành tên đơn vị duy trì cho SQL Server của bạn.
            // Ví dụ: "my-sqlserver-pu" hoặc tên bất kỳ mà bạn đã định nghĩa trong persistence.xml.
            factory = Persistence.createEntityManagerFactory("my-sqlserver-pu");
        }
        // Trả về một EntityManager mới từ factory. Tác vụ này rất nhanh.
        return factory.createEntityManager();
    }

    /**
     * Đóng EntityManagerFactory khi ứng dụng dừng.
     * Việc này giúp giải phóng tất cả các tài nguyên, bao gồm cả các connection pool.
     */
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}