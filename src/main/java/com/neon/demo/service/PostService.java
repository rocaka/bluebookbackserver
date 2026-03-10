package com.neon.demo.service;

import com.neon.demo.entity.Post;

import java.util.List;

public interface PostService {

    // 发post
    Post createPost (String content,String title,String image_url,String creator_name,String creator_id,String creator_avatar);

    //根据postid查找
    List<Post> getPostById (String creator_id);

    //分页查询
    List<Post> getPostsByPage(int pageNumber, int pageSize);

    Post getPostDetail(Integer id);

}
