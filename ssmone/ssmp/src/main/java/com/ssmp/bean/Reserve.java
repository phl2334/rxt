package com.ssmp.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 线下预约表（tb_reserve）
 * status：0 = 待处理，1 = 已处理
 */
@Data
@TableName("tb_reserve")
public class Reserve {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String expertName;      // expert_name      专家账号
    private String questioner;      // questioner       咨询者
    private String area;            // area             面积
    private String address;         // address          地址
    private String plantName;       // plant_name       种植作物
    private String soilCondition;   // soil_condition   土壤条件
    private String plantCondition;  // plant_condition  作物条件
    private String plantDetail;     // plant_detail     作物详细信息
    private String phone;           // phone            电话
    private String message;         // message          留言
    private String answer;          // answer           专家回复
    private Integer status;         // status           0 待处理 / 1 已处理
}