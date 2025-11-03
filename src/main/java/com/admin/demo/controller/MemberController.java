package com.admin.demo.controller;

import com.admin.demo.entity.Member;
import com.admin.demo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {
    
    @Autowired
    private MemberService memberService;
    
    // 添加会员
    @PostMapping
    public String addMember(@RequestBody Member member) {
        try {
            memberService.addMember(member);
            return "会员添加成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "会员添加失败";
        }
    }
    
    // 根据ID删除会员
    @DeleteMapping("/{id}")
    public String deleteMemberById(@PathVariable Long id) {
        try {
            memberService.deleteMemberById(id);
            return "会员删除成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "会员删除失败";
        }
    }
    
    // 更新会员信息
    @PutMapping
    public String updateMember(@RequestBody Member member) {
        try {
            memberService.updateMember(member);
            return "会员更新成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "会员更新失败";
        }
    }
    
    // 根据ID查询会员
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }
    
    // 查询所有会员
    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }
}