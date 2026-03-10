package com.neon.demo.controller;


import com.neon.demo.dto.Result;
import com.neon.demo.entity.Post;
import com.neon.demo.mapper.PostMapper;
import com.neon.demo.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PostController {

    @Autowired
    private PostMapper postMapper;
    @Autowired
    private PostService postService;

    @GetMapping("/post")
    public Result allPost(){
        List<Post> data = postMapper.allpost();
        if(data != null){

            return  Result.success(data);
        }
        else return Result.error("创建失败");

    }

    @PostMapping ("/post/create")
    public Result createPost (@RequestParam String content, @RequestParam String title,@RequestParam  String image_url,
                              @RequestParam String creator_name,@RequestParam String creator_id,@RequestParam String creator_avatar)
    {
        Post data = postService.createPost(content,title,image_url,creator_name,creator_id,creator_avatar);

                if(data != null){

                    return  Result.success(data);
                }
                else return Result.error("创建失败");
    }

    @GetMapping("/post/{creator_id}")
    public Result getPostById (@PathVariable String creator_id){

        List<Post> data = postService.getPostById(creator_id);

        if(data != null){
            return  Result.success(data);
        }
        else return Result.error("查询失败");
    }

    @GetMapping("/post/detail/{id}")
    public Result getPostDetail (@PathVariable Integer id){

         Post data = postService.getPostDetail(id);

        if(data != null){
            return  Result.success(data);
        }
        else return Result.error("查询失败");
    }

    @GetMapping("/post/{pagenumber}/{pageSize}")
    public Result getPostsByPage(@PathVariable int pageNumber,@PathVariable int pageSize){

        List<Post> data = postService.getPostsByPage(pageNumber,pageSize);

        if(data != null){
            return  Result.success(data);
        }
        else return Result.error("查询失败");


    }





}
