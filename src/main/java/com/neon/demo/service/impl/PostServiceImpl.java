package com.neon.demo.service.impl;
import com.neon.demo.entity.Post;
import com.neon.demo.mapper.PostMapper;
import com.neon.demo.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Slf4j // 日志
@RequiredArgsConstructor  // 自动注入依赖
@Transactional  // 事务管理
public class PostServiceImpl implements PostService {

    private final PostMapper postMapper;

    @Override
    public Post createPost (String content,String title,String image_url,String creator_name,String creator_id,String creator_avatar){
        Post post = new Post();
        post.setContent(content);
        post.setTitle(title);
        post.setImage_url(image_url);
        post.setCreator_name(creator_name);
        post.setCreator_id(creator_id);
        post.setCreator_avatar(creator_avatar);
       int i = postMapper.createPost(post);
       if(i>0){
           return post;
       }
       return post;
    }
    @Override
    public List<Post> getPostById (String creator_id){

      return  postMapper.getPostById(creator_id);

    }

    @Override
    public List<Post> getPostsByPage(int pageNumber, int pageSize){

        return postMapper.getPostsByPage(pageNumber,pageSize);

    }

    @Override
    public Post getPostDetail(Integer id) {

        return postMapper.getPostDetail(id);
    }




}
