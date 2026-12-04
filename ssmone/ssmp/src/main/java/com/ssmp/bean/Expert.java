package com.ssmp.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 专家表（tb_expert）
 *
 * 注意：这张表没有自增 id，主键是 user_name（专家的登录账号，字符串）。
 * 所以 @TableId 要指定 value = "user_name" 且 type = IdType.INPUT（插入时自己给值）。
 */
@Data
@TableName("tb_expert")
public class Expert {

    @TableId(value = "user_name", type = IdType.INPUT)
    private String userName;    // 专家账号（主键）

    private String realName;    // real_name   姓名
    private String phone;       // phone       电话
    private String profession;  // profession  从事专业
    private String position;    // position    职称
    private String belong;      // belong      单位
}