package dao.impl;

import dao.CartDao;
import model.Cart;
import util.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDaoImpl implements CartDao {

    @Override
    public boolean insertCartItem(int memberId, int productId, int quantity) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DbConnection.getConnection();

            String checkSql = "SELECT quantity FROM cart WHERE member_id = ? AND product_id = ?";
            pstmt = conn.prepareStatement(checkSql);
            pstmt.setInt(1, memberId);
            pstmt.setInt(2, productId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                int newQty = rs.getInt("quantity") + quantity;
                String updateSql = "UPDATE cart SET quantity = ? WHERE member_id = ? AND product_id = ?";
                PreparedStatement updatePstmt = conn.prepareStatement(updateSql);
                updatePstmt.setInt(1, newQty);
                updatePstmt.setInt(2, memberId);
                updatePstmt.setInt(3, productId);
                int rows = updatePstmt.executeUpdate();
                updatePstmt.close();
                System.out.println("更新購物車商品數量：" + rows + " 筆");
                return rows > 0;
            } else {
                String insertSql = "INSERT INTO cart (member_id, product_id, quantity) VALUES (?, ?, ?)";
                PreparedStatement insertPstmt = conn.prepareStatement(insertSql);
                insertPstmt.setInt(1, memberId);
                insertPstmt.setInt(2, productId);
                insertPstmt.setInt(3, quantity);
                int rows = insertPstmt.executeUpdate();
                insertPstmt.close();
                System.out.println("新增購物車商品：" + rows + " 筆");
                return rows > 0;
            }

        } catch (SQLException e) {
            System.out.println("CartDaoImpl.insertCartItem 錯誤：" + e.getMessage());
            e.printStackTrace();
        } finally {
            DbConnection.close(conn, pstmt, rs);
        }
        return false;
    }

    @Override
    public List<Cart> getCartByMember(int memberId) {
        List<Cart> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DbConnection.getConnection();
            String sql = "SELECT c.cart_id, c.member_id, p.product_id, p.name, p.price, c.quantity " +
                         "FROM cart c JOIN product p ON c.product_id = p.product_id WHERE c.member_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, memberId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Cart c = new Cart();
                c.setCartId(rs.getInt("cart_id"));
                c.setMemberId(rs.getInt("member_id"));
                c.setProductId(rs.getInt("product_id"));
                c.setProductName(rs.getString("name"));
                c.setPrice(rs.getDouble("price"));
                c.setQuantity(rs.getInt("quantity"));
                list.add(c);
            }

            System.out.println("查詢購物車成功，共 " + list.size() + " 筆");

        } catch (SQLException e) {
            System.out.println("CartDaoImpl.getCartByMember 錯誤：" + e.getMessage());
        } finally {
            DbConnection.close(conn, pstmt, rs);
        }

        return list;
    }

    @Override
    public void deleteCartItem(int memberId, String productName) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DbConnection.getConnection();
            String sql = "DELETE FROM cart WHERE member_id = ? AND product_id = (SELECT product_id FROM product WHERE name = ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, memberId);
            pstmt.setString(2, productName);
            int rows = pstmt.executeUpdate();
            System.out.println("刪除購物車商品：" + rows + " 筆");

        } catch (SQLException e) {
            System.out.println("CartDaoImpl.deleteCartItem 錯誤：" + e.getMessage());
        } finally {
            DbConnection.close(conn, pstmt, null);
        }
    }

    @Override
    public void clearCart(int memberId) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DbConnection.getConnection();
            String sql = "DELETE FROM cart WHERE member_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, memberId);
            int rows = pstmt.executeUpdate();
            System.out.println("清空購物車，刪除 " + rows + " 筆");

        } catch (SQLException e) {
            System.out.println("CartDaoImpl.clearCart 錯誤：" + e.getMessage());
        } finally {
            DbConnection.close(conn, pstmt, null);
        }
    }
}




