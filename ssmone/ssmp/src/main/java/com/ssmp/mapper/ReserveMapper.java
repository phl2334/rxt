package com.ssmp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ssmp.bean.Reserve;
import org.apache.ibatis.annotations.Mapper;

/** 线下预约的 Mapper（增删改查由 BaseMapper 提供） */
@Mapper
public interface ReserveMapper extends BaseMapper<Reserve> {
}