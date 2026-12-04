package com.ssmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ssmp.bean.Expert;
import com.ssmp.mapper.ExpertMapper;
import com.ssmp.service.ExpertService;
import org.springframework.stereotype.Service;

/**
 * 专家业务实现
 * ServiceImpl<Mapper, 实体> 已经把所有基础增删改查都实现了，
 * 这里不用写代码，直接 @Service 交给 Spring 管就行
 */
@Service
public class ExpertServiceImpl extends ServiceImpl<ExpertMapper, Expert> implements ExpertService {
}