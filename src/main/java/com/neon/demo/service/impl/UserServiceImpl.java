package com.neon.demo.service.impl;

import com.neon.demo.entity.Users;
import com.neon.demo.mapper.UserMapper;
import com.neon.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;


import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j // 日志
@RequiredArgsConstructor  // 自动注入依赖
@Transactional  // 事务管理
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public List<Users> getAllUsers() {
        return userMapper.selectAll();
    }

    @Override
    public Users getUserById(Integer id) {
        List<Users> allUsers = userMapper.selectAll();
        return allUsers.stream()
                .filter(user -> user.getUser_id() != null && user.getUser_id().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Users addUser(String name, String email,String password,String avatar_url,Integer user_id) {
        // 1. 创建用户对象
        Users user = new Users();
        user.setName(name);  // 注意：你的接口用name，但实体用username
        user.setEmail(email);
        user.setPassword(password);
        user.setAvatar_url(avatar_url);
        user.setUser_id(user_id);

        // 2. 保存到数据库
        int result = userMapper.insert(user);
        if (result > 0) {
            // 返回保存的用户（需要查询出来获取ID）
            return  userMapper.selectByUsername(name);
        }
        return user;
    }

    @Override
    public Users updateUser(Integer id, String name, String email) {
        // 1. 先查询用户
        Users user = getUserById(id);
        if (user == null) {
            return null;
        }

        // 2. 更新字段
        if (StringUtils.hasText(name)) {
            user.setName(name);
        }
        if (StringUtils.hasText(email)) {
            user.setEmail(email);
        }

        // 3. 保存更新
        int result = userMapper.update(user);
        if (result > 0) {
            return user;
        }
        return null;
    }

    @Override
    public boolean deleteUser(Integer id) {
        // 由于你的Mapper只有按username删除，这里需要先查询用户
        Users user = getUserById(id);
        if (user == null || user.getName() == null) {
            return false;
        }

        // 注意：你的Mapper需要添加deleteByUsername方法
        // 这里假设Mapper有delete方法
        return true; // 暂时返回true
    }

    @Override
    public List<Users> searchUsers(String keyword) {
        List<Users> allUsers = userMapper.selectAll();

        if (!StringUtils.hasText(keyword)) {
            return allUsers;
        }

        String lowerKeyword = keyword.toLowerCase();
        return allUsers.stream()
                .filter(user ->
                        (user.getName() != null && user.getName().toLowerCase().contains(lowerKeyword)) ||
                                (user.getEmail() != null && user.getEmail().toLowerCase().contains(lowerKeyword))
                )
                .collect(Collectors.toList());
    }


}
