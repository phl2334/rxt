package com.ssmp.vo;

import lombok.Data;

/**
 * 返回给前端的专家对象（VO = 专门用来返回给页面的对象）
 *
 * 数据库里叫 real_name / position / profession / belong，
 * 但前端 Vue 页面里写的是 name / title / specialty / company，
 * 所以在这里“翻译”一下，前端那 4 个页面就不用改字段名了。
 */
@Data
public class ExpertVO {

    private String id;         // 专家账号（user_name）
    private String name;       // 姓名（real_name）
    private String title;      // 职称（position）
    private String specialty;  // 从事专业（profession）
    private String phone;      // 电话
    private String company;    // 单位（belong）
}