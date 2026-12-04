package com.ssmp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ssmp.bean.Expert;

/**
 * 专家业务接口
 * 继承 IService 后，list() / page() / getById() 这些常用方法都不用自己写
 */
public interface ExpertService extends IService<Expert> {
}