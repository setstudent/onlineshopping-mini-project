package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DbConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/onlineshopping";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    // ✅ 測試連線主程式
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("✅ 資料庫連線成功！");
        } else {
            System.out.println("❌ 資料庫連線失敗！");
        }
        close(conn, null, null);
    }

    // ✅ 建立資料庫連線
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("❌ 找不到 MySQL 驅動程式");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ 連線資料庫時發生錯誤");
            e.printStackTrace();
        }
        return conn;
    }

    // ✅ 關閉連線、Statement、ResultSet
    public static void close(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (pstmt != null) pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}