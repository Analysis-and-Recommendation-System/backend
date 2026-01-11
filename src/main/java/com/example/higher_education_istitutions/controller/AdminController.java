package com.example.higher_education_istitutions.controller;


import com.example.higher_education_istitutions.entity.Admin;
import com.example.higher_education_istitutions.entity.College;
import com.example.higher_education_istitutions.entity.Result;
import com.example.higher_education_istitutions.entity.User;
import com.example.higher_education_istitutions.service.AdminService;
import com.example.higher_education_istitutions.service.CollegeService;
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
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@Validated
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private CollegeService collegeService;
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
    @GetMapping("/searchallusers")
    public Result<List<User>> list(/*@RequestHeader(name = "Authorization") String token*/){
        List<User> users = adminService.list();
        return Result.success(users);
    }

    @GetMapping("/searchusersByUsername")
    public Result<List<User>> listByUsername(@RequestParam @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位") String username){

        if (username == null ) {
            return Result.error("用户名不能为空");
        }
        List<User> users = adminService.listByUsername(username);

        return Result.success(users);
    }

    @GetMapping("/searchusersByNickname")
    public Result<List<User>> listByNickname(String nickname){
        List<User> users = adminService.listByNickname(nickname);
        return Result.success(users);
    }

    @PostMapping("/addUser")
    public Result add( @RequestParam @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位") String username,     @RequestParam @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{6,16}$",
            message = "密码必须包含大小写字母和数字，可以包含特殊字符 @$!%*?&")String password,String nickname,String email){
        adminService.add(username,password,nickname,email);
        return Result.success();
    }

    @DeleteMapping("/deleteUser")
    public Result delete(@RequestParam @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位") String username){
        adminService.delete(username);
        return Result.success();
    }

    @PatchMapping("/updateUser")
    public Result updateUser(@RequestParam @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位")String username){
        adminService.updateUser(username);
        return Result.success();
    }
    @GetMapping("/searchallUniversityData")
    public Result<List<Map<String,Object>>> listcollege(/*@RequestHeader(name = "Authorization") String token*/){
        try {
            List<Map<String, Object>> colleges = adminService.listColleges();
            return Result.success("查询成功",colleges);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    @GetMapping("/advanced")
    public Result queryByMultipleConditions(
            @RequestParam(required = false) String collegeName,
            @RequestParam(required = false) String batch,
            @RequestParam(required = false) String examineeType,
            @RequestParam(required = false) Integer minScore,
            @RequestParam(required = false) Integer maxScore) {
        try {
            List<Map<String, Object>> result = collegeService.queryByMultipleConditions(
                    collegeName, batch, examineeType, minScore, maxScore
            );
            return Result.success("查询成功", result);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    @PostMapping("/addCollegeData")
    public Result add( @RequestParam(required = false) String collegeName,
                       @RequestParam(required = false) String batch,
                       @RequestParam(required = false) String examineeType,
                       @RequestParam(required = false) Integer minScore,
                       @RequestParam(required = false) Integer year,
                       @RequestParam(required = false) String institution_code,
                       @RequestParam(required = false) Integer minRank,
                       @RequestParam(required = false) Integer minScoreDifference,
                       @RequestParam(required = false) Integer batch_line,
                       @RequestParam(required = false) String remark,
                       @RequestParam(required = false) String province){
        try {
            adminService.addCollegeData(
                    collegeName, batch, examineeType, minScore, year,institution_code,minRank,minScoreDifference,batch_line,remark,province
            );
            return Result.success("添加成功");
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("添加失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/deleteCollegeData")
    public Result deleteCollegeData(@RequestParam(required = false) String institution_code){
        adminService.deleteCollegeData(institution_code);
        return Result.success();
    }

    @PatchMapping("/updateCollegeData")
    public Result updateCollegeData(@RequestParam(required = false) String collegeName,
                                    @RequestParam(required = false) String batch,
                                    @RequestParam(required = false) String examineeType,
                                    @RequestParam(required = false) Integer minScore,
                                    @RequestParam(required = false) Integer year,
                                    @RequestParam(required = false) String institution_code,
                                    @RequestParam(required = false) Integer minRank,
                                    @RequestParam(required = false) Integer minScoreDifference,
                                    @RequestParam(required = false) Integer batch_line,
                                    @RequestParam(required = false) String remark,
                                    @RequestParam(required = false) String province){
        adminService.updateCollegeData(collegeName, batch, examineeType, minScore, year,institution_code,minRank,minScoreDifference,batch_line,remark,province);
        return Result.success();
    }
}
