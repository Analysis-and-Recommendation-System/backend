package com.example.higher_education_istitutions.service;

import com.example.higher_education_istitutions.entity.Admin;
import com.example.higher_education_istitutions.entity.College;
import com.example.higher_education_istitutions.entity.User;

import java.util.List;
import java.util.Map;

public interface AdminService {
    //根据用户数据查询用户
    Admin findByAdminName(String adminname);
    //注册
    void update(Admin admin);
    //更新头像
    void updateAvatar(String avatarUrl);

    //更新密码
    void updatePwd(String newPwd);

    //用户查询
    List<User> list();
    //通过用户id查询
    List<User> listByUsername(String username);

    List<User> listByNickname(String nickname);

    //新增用户
    void add(String username,String password,String nickname,String email);

    //删除用户
    void delete(String username);

    //修改用户信息
    void updateUser(String username);

    //查询所有高校信息
    List<Map<String, Object>> listColleges();

    void addCollegeData(String collegeName, String batch, String examineeType, Integer minScore, Integer year, String institution_code, Integer minRank, Integer minScoreDifference, Integer batch_line, String remark,String province);

    void deleteCollegeData(String institution_code);


    void updateCollegeData(String collegeName, String batch, String examineeType, Integer minScore, Integer year, String institution_code, Integer minRank, Integer minScoreDifference, Integer batch_line, String remark,String province);
}
