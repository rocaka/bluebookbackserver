package com.neon.demo.controller;


import com.neon.demo.dto.Result;
import com.neon.demo.entity.Users;
import com.neon.demo.mapper.UserMapper;
import com.neon.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserService userService;

    // 测试连接
    @GetMapping("/")
    public String hello() {
        return "✅ 服务运行正常！";
    }

    // 1. 查询所有用户
    @GetMapping("/users")
    public List<Users> getAllUsers() {
        return userMapper.selectAll();
    }

    // 2. 根据用户名查询
    @GetMapping("/users/{username}")
    public Users getUserByUsername(@PathVariable String username) {
        return userMapper.selectByUsername(username);
    }


    // 3. 添加用户
    @PostMapping("/users/add")
    public Result addUser(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam(required = false) Integer user_id,
            @RequestParam(required = false) String avatar_url
            ) {
           Users data = userService.addUser(username,email,password,avatar_url,user_id);
            if (data != null)
            return Result.success(data);
            else return  null;
    }

    // 4. 更新用户
    @PostMapping("/users/update")
    public String updateUser(
            @RequestParam String username,
            @RequestParam(required = false) String avatar_url,
            @RequestParam(required = false) String email  ) {

        // 先查询用户是否存在
        Users user = userMapper.selectByUsername(username);
        if (user == null) {
            return "用户不存在: " + username;
        }

        // 更新字段
        if (email != null) {
            user.setEmail(email);
        }
        if (avatar_url != null) {
            user.setAvatar_url(avatar_url);
        }

        int result = userMapper.update(user);
        return "更新" + (result > 0 ? "成功" : "失败") + "，影响行数: " + result;
    }

    //用户登录
    @PostMapping("/user/login")
     public  Result login ( @RequestParam String email, @RequestParam String password){
             Users users = userMapper.login(email,password);
        System.out.println(Result.success(users));
             return Result.success(users);
    }
}
