package com.wyc.secondhandbooks.controller;

import com.wyc.secondhandbooks.model.DTO.LoginDTO;
import com.wyc.secondhandbooks.model.DTO.RegisterDTO;
import com.wyc.secondhandbooks.service.UserService;
import com.wyc.secondhandbooks.util.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 王亚川
 */
@RestController
@CrossOrigin
public class userController {

    @Resource
    UserService userService;



    @PostMapping("/register")
    public Result register(@RequestBody RegisterDTO user) {
        userService.register(user);
        return Result.success("注册成功");

    }


    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO){
        userService.login(loginDTO);
        return Result.success("登录成功");
    }
}
