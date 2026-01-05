package com.example.higher_education_istitutions.service.impl;

import com.example.higher_education_istitutions.entity.Admin;
import com.example.higher_education_istitutions.entity.User;
import com.example.higher_education_istitutions.mapper.user.AdminMapper;
import com.example.higher_education_istitutions.mapper.user.UserMapper;
import com.example.higher_education_istitutions.service.AdminService;
import com.example.higher_education_istitutions.utils.Md5Util;
import com.example.higher_education_istitutions.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin findByAdminName(String adminname) {
        Admin a = adminMapper.findAdminName(adminname);
        return a;
    }

    @Override
    public void update(Admin admin) {
        admin.setUpdateTime(LocalDateTime.now());
        adminMapper.update(admin);
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        adminMapper.updateAdminAvatar(avatarUrl,id);
    }

    @Override
    public void updatePwd(String newPwd) {
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        adminMapper.updateAdminPwd(Md5Util.getMD5String(newPwd),id);
    }
}
