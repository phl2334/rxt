package com.ssmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ssmp.bean.Expert;
import org.apache.ibatis.annotations.Mapper;

/**
 * 专家的 Mapper
 * 继承 BaseMapper 后，增删改查的方法 MyBatis-Plus 已经帮我们写好了，
 * 所以这里一个方法都不用写（和 OrderMapper 一模一样）
 */
@Mapper
public interface ExpertMapper extends BaseMapper<Expert> {
}