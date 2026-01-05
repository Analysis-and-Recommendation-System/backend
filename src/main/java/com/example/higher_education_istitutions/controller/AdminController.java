package com.example.higher_education_istitutions.controller;


import com.example.higher_education_istitutions.entity.Admin;
import com.example.higher_education_istitutions.entity.Result;
import com.example.higher_education_istitutions.entity.User;
import com.example.higher_education_istitutions.service.AdminService;
import com.example.higher_education_istitutions.utils.JwtUtil;
import com.example.higher_education_istitutions.utils.Md5Util;
import com.example.higher_education_istitutions.utils.ThreadLocalUtil;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@Validated
public class AdminController {

    @Autowired
    private AdminService adminService;
    @PostMapping("/login")
    public Result<String> login(@Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位") String adminname, @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{6,16}$",
            message = "密码必须包含大小写字母和数字，可以包含特殊字符 @$!%*?&")String password){
        //查询用户是否存在
        Admin loginAdmin = adminService.findByAdminName(adminname);
        if(loginAdmin == null){
            return Result.error("用户名错误");
        }
        //判断密码是否正确
        if(Md5Util.getMD5String(password).equals(loginAdmin.getPassword())){
            //登陆成功
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",loginAdmin.getId());
            claims.put("adminname",loginAdmin.getAdminname());
            String token = JwtUtil.genToken(claims);
            return Result.success(token);
        }
        return Result.error("密码错误");
    }
    @GetMapping("/adminInfo")
    public Result<Admin> AdminInfo(/*@RequestHeader(name = "Authorization") String token*/){
        /*Map<String,Object> map =   JwtUtil.parseToken(token);
        String username = (String) map.get("username");*/
        Map<String,Object> map = ThreadLocalUtil.get();
        String adminname = (String) map.get("adminname");
        Admin admin =adminService.findByAdminName(adminname);
        return Result.success(admin);
    }

    @PutMapping("/update")
    public Result update(@RequestBody @Validated Admin admin){
        adminService.update(admin);
        return Result.success();
    }

    @PatchMapping("/updateAvatar")
    public Result updateAvatar(@RequestParam @URL String avatarUrl){
        adminService.updateAvatar(avatarUrl);
        return Result.success();
    }

    @PatchMapping("/updatePwd")
    public Result updatePwd(@RequestBody Map<String,String> params){
        //校验参数
        String oldPwd = params.get("old_pwd");
        String newPwd = params.get("new_pwd");
        String rePwd = params.get("re_pwd");

        if (!StringUtils.hasLength(oldPwd) || !StringUtils.hasLength(newPwd) || !StringUtils.hasLength(rePwd)){
            return Result.error("缺少必要参数");
        }
        //校验原密码是否正确
        Map<String,Object> map = ThreadLocalUtil.get();
        String adminname = (String) map.get("adminname");
        Admin loginAdmin = adminService.findByAdminName(adminname);
        if (!loginAdmin.getPassword().equals(Md5Util.getMD5String(oldPwd))){
            return Result.error("原密码填写不正确");
        }
        //newPwd与rePwd是否一样
        if (!rePwd.equals(newPwd)){
            return Result.error("两次填写的新密码不正确");
        }
        //调用service
        adminService.updatePwd(newPwd);
        return Result.success();
    }

}
