package service.impl;

import dao.MemberDao;
import dao.impl.MemberDaoImpl;
import model.Member;
import service.MemberService;

public class MemberServiceImpl implements MemberService {

    private MemberDao memberDao = new MemberDaoImpl();

    @Override
    public Member login(String username, String password) {
        return memberDao.loginMember(username, password);
    }

	@Override
	public boolean register(Member member) {
		// TODO Auto-generated method stub
		return memberDao.addMember(member);
	}
}