package com.admin.demo.service;

import com.admin.demo.entity.Member;
import java.util.List;

public interface MemberService {
    // 添加会员
    void addMember(Member member);
    
    // 根据ID删除会员
    void deleteMemberById(Long id);
    
    // 更新会员信息
    void updateMember(Member member);
    
    // 根据ID查询会员
    Member getMemberById(Long id);
    
    // 查询所有会员
    List<Member> getAllMembers();
}