package com.admin.demo.dao.impl;

import com.admin.demo.dao.MemberDao;
import com.admin.demo.entity.Member;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public class MemberDaoImpl implements MemberDao {
    
    // 模拟数据库表
    private static List<Member> members = new ArrayList<>();
    
    // 初始化一些样例数据
    static {
        members.add(new Member("张三", "zhangsan@example.com", "13800138000", 2, new Date()));
        members.add(new Member("李四", "lisi@example.com", "13900139000", 2, new Date()));
        members.add(new Member("王五", "wangwu@example.com", "13700137000", 2, new Date()));
        members.add(new Member("赵六", "zhaoliu@example.com", "13600136000", 2, new Date()));
        members.add(new Member("孙七", "sunqi@example.com", "13500135000", 2, new Date()));
    }
    
    @Override
    public void addMember(Member member) {
        // 模拟自动生成ID
        member.setId((long) (members.size() + 1));
        members.add(member);
    }
    
    @Override
    public void deleteMemberById(Long id) {
        members.removeIf(member -> member.getId().equals(id));
    }
    
    @Override
    public void updateMember(Member member) {
        Optional<Member> optionalMember = members.stream()
                .filter(m -> m.getId().equals(member.getId()))
                .findFirst();
        
        if (optionalMember.isPresent()) {
            Member existingMember = optionalMember.get();
            existingMember.setUsername(member.getUsername());
            existingMember.setEmail(member.getEmail());
            existingMember.setPhone(member.getPhone());
            existingMember.setLevel(member.getLevel());
            existingMember.setRegistrationTime(member.getRegistrationTime());
        }
    }
    
    @Override
    public Member getMemberById(Long id) {
        return members.stream()
                .filter(member -> member.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public List<Member> getAllMembers() {
        return members;
    }
}