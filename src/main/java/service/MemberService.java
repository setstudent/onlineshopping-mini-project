package service;

import model.Member;

public interface MemberService {
    Member login(String username, String password);
    boolean register(Member member); 
}
