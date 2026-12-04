package com.ssmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ssmp.bean.Question;
import org.apache.ibatis.annotations.Mapper;

/** 在线提问的 Mapper（增删改查由 BaseMapper 提供） */
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
}