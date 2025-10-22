package com.demo.configs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {

    private static final String HOST_NAME = "DESKTOP-FB0Q68I"; 
    private static final String INSTANCE_NAME = "MSSQLSERVER2022"; 
    private static final String dbName = "LTWUTE"; 
    private static final String userID = "sa"; 
    private static final String password = "123"; 
    private static final String DRIVER_CLASS = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    
    public static Connection getConnection() {
        Connection conn = null;
        String url = null; 
        
        try {
            Class.forName(DRIVER_CLASS);
            
            // URL kết nối chuẩn: host\instanceName
            url = "jdbc:sqlserver://" + HOST_NAME + "\\" + INSTANCE_NAME + 
                  ";databaseName=" + dbName + 
                  ";user=" + userID + 
                  ";password=" + password + 
                  ";encrypt=false;" + 
                  ";trustServerCertificate=true;"; 

            conn = DriverManager.getConnection(url); 
            
            System.out.println("LOG: Connection successful."); 

        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: SQL Server JDBC Driver not found. Check pom.xml or WEB-INF/lib.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("FATAL ERROR: Database connection failed.");
            System.err.println("Message: " + e.getMessage());
            e.printStackTrace();
        }
        return conn; 
    }
}