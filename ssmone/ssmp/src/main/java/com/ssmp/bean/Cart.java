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
@TableName("tb_shoppingcart")
public class Cart {
    @TableId(type = IdType.AUTO)
    private Integer shoppingId;

    private Integer orderId;

    private Integer count;

    private String ownName;

    @JsonFormat(pattern = "yyyy-mm-dd HH:MM:SS")
    private Date createTime ;

    @JsonFormat(pattern = "yyyy-mm-dd HH:MM:SS")
    private Date updateTime ;



}
