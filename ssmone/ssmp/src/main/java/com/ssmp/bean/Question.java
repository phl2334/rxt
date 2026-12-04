package com.ssmp.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 在线提问表（tb_question）
 * status：0 = 还没回答，1 = 专家已回复
 */
@Data
@TableName("tb_question")
public class Question {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String expertName;   // expert_name  专家的账号（对应 tb_expert.user_name）
    private String questioner;   // questioner   提问者
    private String phone;        // phone        手机号
    private String plantName;    // plant_name   农作物名称
    private String title;        // title        标题
    private String question;     // question     问题内容
    private String answer;       // answer       专家回答
    private Integer status;      // status       0 未回复 / 1 已回复
}