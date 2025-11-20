package dao;

import model.Member;

public interface MemberDao {
    
    // 登入會員
    Member loginMember(String username, String password);

    // 新增會員（註冊）
    boolean addMember(Member member);
}
