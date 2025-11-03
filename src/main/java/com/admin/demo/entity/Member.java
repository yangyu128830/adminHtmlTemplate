package com.admin.demo.entity;

import java.util.Date;

public class Member {
    private Long id;
    private String username;
    private String email;
    private String phone;
    private Integer level;
    private Integer points;
    private Date registrationTime;
    
    // 构造方法
    public Member() {
    }
    
    public Member(String username, String email, String phone, Integer level, Date registrationTime) {
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.level = level;
        this.points = calculatePoints(level);
        this.registrationTime = registrationTime;
    }
    
    // 根据会员等级计算积分
    private Integer calculatePoints(Integer level) {
        switch(level) {
            case 1:
                return 100;
            case 2:
                return 300;
            case 3:
                return 500;
            default:
                return 0;
        }
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public Integer getLevel() {
        return level;
    }
    
    public void setLevel(Integer level) {
        this.level = level;
        this.points = calculatePoints(level);
    }
    
    public Integer getPoints() {
        return points;
    }
    
    public void setPoints(Integer points) {
        this.points = points;
    }
    
    public Date getRegistrationTime() {
        return registrationTime;
    }
    
    public void setRegistrationTime(Date registrationTime) {
        this.registrationTime = registrationTime;
    }
}