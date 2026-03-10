package com.neon.demo.entity;


import lombok.Data;

@Data
public class Users {
    private Integer user_id;
    private String name;
    private String email;
    private String password;
    private String avatar_url;
}
