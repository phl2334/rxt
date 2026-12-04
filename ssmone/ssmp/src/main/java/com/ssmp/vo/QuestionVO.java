package com.ssmp.vo;

import lombok.Data;

/**
 * 返回给前端的问答对象
 * 前端页面里用的是 asker（提问者）和 expertName（专家），所以这里也翻译一下。
 */
@Data
public class QuestionVO {

    private Integer id;
    private String title;       // 标题
    private String question;    // 问题内容
    private String answer;      // 专家回答
    private String asker;       // 提问者（数据库 questioner）
    private String expertName;  // 专家账号（数据库 expert_name）
    private String plantName;   // 农作物名称
    private String phone;       // 手机号
    private Integer status;     // 0 未回复 / 1 已回复
}