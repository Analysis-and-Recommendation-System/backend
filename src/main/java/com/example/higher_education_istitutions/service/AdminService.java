package com.example.higher_education_istitutions.service;

import com.example.higher_education_istitutions.entity.Admin;

public interface AdminService {
    //根据用户数据查询用户
    Admin findByAdminName(String adminname);
    //注册
    void update(Admin admin);
    //更新头像
    void updateAvatar(String avatarUrl);

    //更新密码
    void updatePwd(String newPwd);
}
