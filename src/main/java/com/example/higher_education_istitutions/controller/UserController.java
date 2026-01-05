package com.example.higher_education_istitutions.controller;

import com.example.higher_education_istitutions.entity.Result;
import com.example.higher_education_istitutions.entity.User;
import com.example.higher_education_istitutions.service.UserService;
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
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位") String username,
                           @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{6,16}$",
            message = "密码必须包含大小写字母和数字，可以包含特殊字符 @$!%*?&") String password,
                           @Pattern(regexp = "^\\S{1,10}$",
            message = "昵称为1-10个非空字符") String nickname,
                           @org.hibernate.validator.constraints.Email(message = "邮箱格式不正确") String email) {

            User u = userService.findByUserName(username);
            if (u == null) {
                userService.register(username, password, nickname, email);
                return Result.success();
            } else {
                return Result.error("用户名已经被占用");
            }

    }

    @PostMapping("/login")
    public Result<String> login(@Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$",
            message = "用户名只能包含字母、数字和下划线，长度为5-16位") String username,     @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{6,16}$",
            message = "密码必须包含大小写字母和数字，可以包含特殊字符 @$!%*?&")String password){
        //查询用户是否存在
        User loginUser = userService.findByUserName(username);
        if(loginUser == null){
            return Result.error("用户名错误");
        }
        //判断密码是否正确
        if(Md5Util.getMD5String(password).equals(loginUser.getPassword())){
            //登陆成功
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",loginUser.getId());
            claims.put("username",loginUser.getUsername());
            String token = JwtUtil.genToken(claims);
            return Result.success(token);
        }
        return Result.error("密码错误");
    }
    @GetMapping("/userInfo")
    public Result<User> userInfo(/*@RequestHeader(name = "Authorization") String token*/){
        /*Map<String,Object> map =   JwtUtil.parseToken(token);
        String username = (String) map.get("username");*/
        Map<String,Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User user =userService.findByUserName(username);
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result update(@RequestBody @Validated User user){
        userService.update(user);
        return Result.success();
    }

    @PatchMapping("/updateAvatar")
    public Result updateAvatar(@RequestBody Map<String,String> params){
        String avatarUrl = params.get("avatarUrl");
        userService.updateAvatar(avatarUrl);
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
        String username = (String) map.get("username");
        User loginUser = userService.findByUserName(username);
        if (!loginUser.getPassword().equals(Md5Util.getMD5String(oldPwd))){
            return Result.error("原密码填写不正确");
        }
        //newPwd与rePwd是否一样
        if (!rePwd.equals(newPwd)){
            return Result.error("两次填写的新密码不正确");
        }
        //调用service
        userService.updatePwd(newPwd);
        return Result.success();
    }
}
