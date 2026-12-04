package com.ssmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ssmp.bean.Reserve;
import com.ssmp.mapper.ReserveMapper;
import com.ssmp.service.ReserveService;
import org.springframework.stereotype.Service;

/** 线下预约业务实现 */
@Service
public class ReserveServiceImpl extends ServiceImpl<ReserveMapper, Reserve> implements ReserveService {
}