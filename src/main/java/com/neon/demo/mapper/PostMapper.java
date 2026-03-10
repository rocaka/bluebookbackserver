package com.neon.demo.mapper;


import com.neon.demo.entity.Post;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface PostMapper {

    //1.发布post
    // 插入用户 - 修正列名
    @Insert("INSERT INTO post(content,title,image_url,creator_name,creator_id,creator_avatar) " +
            "VALUES(#{content}, #{title},#{image_url}, #{creator_name}, #{creator_id},#{creator_avatar})")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    int createPost (Post post);

    @Select("SELECT * FROM post WHERE creator_id = #{creator_id}")
    List<Post> getPostById (String creator_id);

    @Select("SELECT * FROM post ")
    List<Post> allpost ();
    // 分页查询帖子
    @Select("SELECT * FROM post " +
            "ORDER BY created_at DESC " +
            "LIMIT #{pageSize} OFFSET ((#{pageNumber} - 1) * #{pageSize})")
    List<Post> getPostsByPage(int pageNumber, int pageSize);

    //获取帖子详情
    @Select("SELECT * FROM post WHERE id = #{id}")
    Post getPostDetail(Integer id);


}
