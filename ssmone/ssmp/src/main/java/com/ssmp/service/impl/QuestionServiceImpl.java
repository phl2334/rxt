package com.ssmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ssmp.bean.Question;
import com.ssmp.mapper.QuestionMapper;
import com.ssmp.service.QuestionService;
import org.springframework.stereotype.Service;

/** 在线提问业务实现 */
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements QuestionService {
}