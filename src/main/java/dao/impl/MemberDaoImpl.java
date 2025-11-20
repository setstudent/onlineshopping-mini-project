package dao.impl;

import dao.MemberDao;
import model.Member;
import util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDaoImpl implements MemberDao {

    @Override
    public Member loginMember(String username, String password) {
        Member member = null;
        String sql = "SELECT * FROM member WHERE username=? AND password=?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                member = new Member();
                member.setId(rs.getInt("id"));
                member.setUsername(rs.getString("username"));
                member.setEmail(rs.getString("email"));
                member.setPassword(rs.getString("password"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DbConnection.close(conn, pstmt, rs);
        }

        return member;
    }

    @Override
    public boolean addMember(Member member) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DbConnection.getConnection();

            // ✅ 檢查 username 是否已存在
            String checkSql = "SELECT COUNT(*) FROM member WHERE username = ?";
            pstmt = conn.prepareStatement(checkSql);
            pstmt.setString(1, member.getUsername());
            rs = pstmt.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("⚠️ 帳號重複：" + member.getUsername());
                return false; // 帳號已存在
            }

            // ✅ 若無重複，執行新增
            String insertSql = "INSERT INTO member (username, email, password) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(insertSql);
            pstmt.setString(1, member.getUsername());
            pstmt.setString(2, member.getEmail());
            pstmt.setString(3, member.getPassword());

            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DbConnection.close(conn, pstmt, rs);
        }

        return false;
    }
}