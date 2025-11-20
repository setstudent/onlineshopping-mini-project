package dao.impl;

import dao.OrderDao;
import model.Cart;
import model.Order;
import model.OrderDetail;
import util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    @Override
    public boolean insertOrder(int memberId, List<Cart> cartList, double totalAmount) {
        Connection conn = null;
        PreparedStatement pstmtOrder = null;
        PreparedStatement pstmtDetail = null;
        ResultSet rs = null;

        try {
            conn = DbConnection.getConnection();
            conn.setAutoCommit(false);

            String sqlOrder = "INSERT INTO orders (member_id, total_amount) VALUES (?, ?)";
            pstmtOrder = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS);
            pstmtOrder.setInt(1, memberId);
            pstmtOrder.setDouble(2, totalAmount);
            pstmtOrder.executeUpdate();

            rs = pstmtOrder.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            String sqlDetail = "INSERT INTO order_detail (order_id, product_name, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";
            pstmtDetail = conn.prepareStatement(sqlDetail);

            for (Cart c : cartList) {
                pstmtDetail.setInt(1, orderId);
                pstmtDetail.setString(2, c.getProductName());
                pstmtDetail.setInt(3, c.getQuantity());
                pstmtDetail.setDouble(4, c.getPrice());
                pstmtDetail.setDouble(5, c.getPrice() * c.getQuantity());
                pstmtDetail.addBatch();
            }
            pstmtDetail.executeBatch();

            conn.commit();
            System.out.println("新增訂單成功：orderId=" + orderId + ", memberId=" + memberId);
            return true;

        } catch (SQLException e) {
            System.out.println("OrderDaoImpl.insertOrder 錯誤：" + e.getMessage());
            try {
                if (conn != null) conn.rollback();
                System.out.println("已回滾交易");
            } catch (SQLException ex) { ex.printStackTrace(); }
        } finally {
            DbConnection.close(null, pstmtDetail, null);
            DbConnection.close(conn, pstmtOrder, rs);
        }
        return false;
    }

    @Override
    public List<Order> getOrdersByMember(int memberId) {
        List<Order> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DbConnection.getConnection();
            String sql = "SELECT order_id, member_id, total_amount, order_date FROM orders WHERE member_id = ? ORDER BY order_id DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, memberId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("order_id"));
                o.setMemberId(rs.getInt("member_id"));
                o.setTotalAmount(rs.getDouble("total_amount"));
                o.setOrderDate(rs.getTimestamp("order_date"));
                list.add(o);
            }
            System.out.println("查詢訂單成功，共 " + list.size() + " 筆");
        } catch (SQLException e) {
            System.out.println("OrderDaoImpl.getOrdersByMember 錯誤：" + e.getMessage());
        } finally {
            DbConnection.close(conn, pstmt, rs);
        }
        return list;
    }

    @Override
    public List<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        List<OrderDetail> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DbConnection.getConnection();
            String sql = "SELECT detail_id, order_id, product_name, quantity, price, subtotal FROM order_detail WHERE order_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, orderId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                OrderDetail d = new OrderDetail();
                d.setDetailId(rs.getInt("detail_id"));
                d.setOrderId(rs.getInt("order_id"));
                d.setProductName(rs.getString("product_name"));
                d.setQuantity(rs.getInt("quantity"));
                d.setPrice(rs.getDouble("price"));
                d.setSubtotal(rs.getDouble("subtotal"));
                list.add(d);
            }
            System.out.println("查詢訂單明細成功，共 " + list.size() + " 筆");
        } catch (SQLException e) {
            System.out.println("OrderDaoImpl.getOrderDetailsByOrderId 錯誤：" + e.getMessage());
        } finally {
            DbConnection.close(conn, pstmt, rs);
        }
        return list;
    }
}


