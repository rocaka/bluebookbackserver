package com.neon.demo.service;

import com.neon.demo.dto.Result;
import com.neon.demo.entity.Users;

import java.util.List;

public interface UserService {

    // 获取所有用户
    List<Users> getAllUsers();

    // 根据ID获取用户
    Users getUserById(Integer id);

    // 添加用户
    Users addUser(String name, String email,String password  ,String avatar_url,Integer user_id);

    // 更新用户
    Users updateUser(Integer id, String name, String email);

    // 删除用户
    boolean deleteUser(Integer id);

    // 搜索用户
    List<Users> searchUsers(String keyword);

}
