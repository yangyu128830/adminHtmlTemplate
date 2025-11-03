package com.admin.demo.service.impl;

import com.admin.demo.dao.MemberDao;
import com.admin.demo.entity.Member;
import com.admin.demo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberDao memberDao;
    
    @Override
    public void addMember(Member member) {
        memberDao.addMember(member);
    }
    
    @Override
    public void deleteMemberById(Long id) {
        memberDao.deleteMemberById(id);
    }
    
    @Override
    public void updateMember(Member member) {
        memberDao.updateMember(member);
    }
    
    @Override
    public Member getMemberById(Long id) {
        return memberDao.getMemberById(id);
    }
    
    @Override
    public List<Member> getAllMembers() {
        return memberDao.getAllMembers();
    }
}