 package com.ssmp.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

 @Data
@ToString
@TableName("tb_user")
public class User {

    private String userName ;

    private String password ;

    private String nickName ;

    private String phone ;

    private String identityNum ;

    private String address ;

    private String role ;

    private Date createTime ;

    private Date updateTime ;

    private Integer integral ;

    private Integer credit  ;

     private String avatar ;

     private String realName ;

 }
