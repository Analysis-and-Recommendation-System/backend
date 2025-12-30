package com.example.higher_education_istitutions.config.controller;

import com.example.higher_education_istitutions.entity.Result;
import com.example.higher_education_istitutions.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public Result register(String username, String password){
        //查询用户
        User u = userService.findByUserName(username);
        if (u=null){
            //没有占用
            //注册
        }else{
            
        }

    }
}
