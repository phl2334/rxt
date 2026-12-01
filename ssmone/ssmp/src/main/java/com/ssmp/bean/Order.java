package com.ssmp.bean;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

@Data
@ToString
@TableName("tb_order")
public class Order {

    @TableId(type = IdType.AUTO)
    private Integer orderId;

    private String title ;

    private Float price ;

    private String content ;

    private Integer orderStatus ;

    private String type ;

    private String picture ;

    private String address ;

    private String ownName ;

    private String cooperationName ;

    @JsonFormat(pattern = "yyyy-mm-dd HH:MM:SS")
    private Date createTime ;

    @JsonFormat(pattern = "yyyy-mm-dd HH:MM:SS")
    private Date updateTime ;

}
