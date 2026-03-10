package com.neon.demo.mapper;

import com.neon.demo.entity.Users;


import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface UserMapper {
    // 查询所有用户
    @Select("SELECT * FROM users ORDER BY id DESC")
    List<Users> selectAll();

    // 根据用户名查询
    @Select("SELECT * FROM users WHERE name = #{name}")
    Users selectByUsername(String name);

    // 插入用户 - 修正列名
    @Insert("INSERT INTO users(name, email,password, user_id, avatar_url) " +
            "VALUES(#{name}, #{email},#{password}, #{user_id}, #{avatar_url})")
    @Options(useGeneratedKeys = true, keyProperty = "user_id")
    int insert(Users user);

    // 更新用户
    @Update("UPDATE users SET name=#{name}, email=#{email}, avatar_url=#{avatar_url} " +
            "WHERE user_id=#{user_id}")
    int update(Users user);

    @Select("SELECT * FROM users WHERE email = #{email} AND password = #{password}")
    Users login(String email , String password);


}
