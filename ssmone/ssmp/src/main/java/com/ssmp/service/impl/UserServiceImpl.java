 package com.ssmp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ssmp.bean.User;
import com.ssmp.mapper.UserMapper;
import com.ssmp.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

 @Service
public class UserServiceImpl extends ServiceImpl<UserMapper,User> implements UserService {

}