package com.example.higher_education_istitutions.service.impl;

import com.example.higher_education_istitutions.entity.Admin;
import com.example.higher_education_istitutions.entity.College;
import com.example.higher_education_istitutions.entity.User;
import com.example.higher_education_istitutions.mapper.user.AdminMapper;
import com.example.higher_education_istitutions.mapper.user.UserMapper;
import com.example.higher_education_istitutions.service.AdminService;
import com.example.higher_education_istitutions.utils.Md5Util;
import com.example.higher_education_istitutions.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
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

    @Override
    public List<User> list() {
        return adminMapper.findAllusers();
    }

    @Override
    public List<User> listByUsername(String username) {
        return adminMapper.findByUserName(username);
    }

    @Override
    public List<User> listByNickname(String nickname) {
        return adminMapper.findByNickName(nickname);
    }

    @Override
    public void add(String username, String password, String nickname, String email) {
        String md5String = Md5Util.getMD5String(password);
        adminMapper.add(username,md5String,nickname,email);
    }

    @Override
    public void delete(String username) {
        adminMapper.delete(username);
    }

    @Override
    public void updateUser(String username) {
        String password = "Abc12345";//默认密码
        String md5String = Md5Util.getMD5String(password);
        adminMapper.updateUser(username,md5String);
    }

    @Override
    public List<Map<String, Object>> listColleges() {
        return adminMapper.listColleges();
    }

    @Override
    public void addCollegeData(String collegeName, String batch, String examineeType, Integer minScore,  Integer year, String institution_code, Integer minRank, Integer minScoreDifference, Integer batch_line, String remark,String province) {
        adminMapper.addColleges(collegeName, batch, examineeType, minScore, year,institution_code,minRank,minScoreDifference,batch_line,remark,province);
    }

    @Override
    public void deleteCollegeData(String institution_code) {
        adminMapper.deleteCollegeData(institution_code);
    }

    @Override
    public void updateCollegeData(String collegeName, String batch, String examineeType, Integer minScore, Integer year, String institution_code, Integer minRank, Integer minScoreDifference, Integer batch_line, String remark, String province) {
        adminMapper.updateCollegeData(collegeName, batch, examineeType, minScore, year,institution_code,minRank,minScoreDifference,batch_line,remark,province);
    }


}
