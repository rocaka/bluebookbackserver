package com.neon.demo.entity;


import lombok.Data;

@Data
public class Post {
    private  Integer id;
    private  String content;
    private  String title;
    private  String image_url;
    private  String creator_name;
    private  String creator_id;
    private  String creator_avatar;
}
